package com.vokennore.aop;

import com.vokennore.jdbc.ConnectionHolder;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;

@Aspect
@Component
public class TransactionAspect {

    private final ConnectionHolder connectionHolder;

    @Autowired
    public TransactionAspect(ConnectionHolder connectionHolder) {
        this.connectionHolder = connectionHolder;
    }

    @Around("@annotation(com.vokennore.aop.Transaction)")
    public Object aroundTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        Connection connection = connectionHolder.getConnection(true);
        try {
            Object result = joinPoint.proceed();
            connectionHolder.commit(connection);
            return result;
        } catch (RuntimeException e) {
            connectionHolder.rollback(connection);
            throw e;
        }
    }
}
