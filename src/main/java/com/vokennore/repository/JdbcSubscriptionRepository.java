package com.vokennore.repository;

import com.vokennore.entity.Subscription;
import com.vokennore.jdbc.ConnectionHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcSubscriptionRepository implements SubscriptionRepository {

    private final ConnectionHolder connectionHolder;

    @Autowired
    public JdbcSubscriptionRepository(ConnectionHolder connectionHolder) {
        this.connectionHolder = connectionHolder;
    }

    @Override
    public Subscription save(Subscription subscription) {
        Connection connection = connectionHolder.getConnection(false);
        String sql = """
            INSERT INTO subscriptions (user_id, course_id, current_lesson, startdate, isfinished, mentor_id)
            VALUES (?, ?, ?, ?, ?, ?)
            ON CONFLICT (user_id, course_id) DO UPDATE SET
            current_lesson = EXCLUDED.current_lesson,
            startdate = EXCLUDED.startdate,
            isfinished = EXCLUDED.isfinished,
            mentor_id = EXCLUDED.mentor_id
            """;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, subscription.getUserId());
            statement.setLong(2, subscription.getCourseId());
            setNullableLong(statement, 3, subscription.getCurrentLesson());
            statement.setDate(4, subscription.getStartDate() != null ? Date.valueOf(subscription.getStartDate()) : null);
            statement.setBoolean(5, Boolean.TRUE.equals(subscription.getIsFinished()));
            setNullableLong(statement, 6, subscription.getMentorId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return subscription;
    }

    @Override
    public Optional<Subscription> findById(Long userId, Long courseId) {
        Connection connection = connectionHolder.getConnection(false);
        String sql = """
            SELECT user_id, course_id, current_lesson, startdate, isfinished, mentor_id
            FROM subscriptions WHERE user_id = ? AND course_id = ?
            """;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, userId);
            statement.setLong(2, courseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Subscription> findAll() {
        Connection connection = connectionHolder.getConnection(false);
        String sql = """
            SELECT user_id, course_id, current_lesson, startdate, isfinished, mentor_id
            FROM subscriptions
            """;
        List<Subscription> result = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                result.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public void deleteById(Long userId, Long courseId) {
        Connection connection = connectionHolder.getConnection(false);
        String sql = """
            DELETE FROM subscriptions WHERE user_id = ? AND course_id = ?
            """;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, userId);
            statement.setLong(2, courseId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Subscription mapRow(ResultSet resultSet) throws SQLException {
        Subscription subscription = new Subscription();
        subscription.setUserId(resultSet.getLong("user_id"));
        subscription.setCourseId(resultSet.getLong("course_id"));

        long currentLesson = resultSet.getLong("current_lesson");
        subscription.setCurrentLesson(resultSet.wasNull() ? null : currentLesson);

        Date startDate = resultSet.getDate("startdate");
        subscription.setStartDate(startDate != null ? startDate.toLocalDate() : null);

        subscription.setIsFinished(resultSet.getBoolean("isfinished"));

        long mentorId = resultSet.getLong("mentor_id");
        subscription.setMentorId(resultSet.wasNull() ? null : mentorId);

        return subscription;
    }

    private void setNullableLong(PreparedStatement statement, int index, Long value) throws SQLException {
        if (value == null) {
            statement.setNull(index, Types.BIGINT);
        } else {
            statement.setLong(index, value);
        }
    }
}
