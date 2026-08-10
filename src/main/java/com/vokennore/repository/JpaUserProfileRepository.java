package com.vokennore.repository;

import com.vokennore.dao.AbstractDao;
import com.vokennore.entity.UserProfile;
import org.springframework.stereotype.Repository;

@Repository
public class JpaUserProfileRepository extends AbstractDao<UserProfile, Long> implements UserProfileRepository {

    public JpaUserProfileRepository() {
        super(UserProfile.class);
    }
}
