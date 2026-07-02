package com.example.backend.repository;

import com.example.backend.entity.UserSearch;
import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserSearchRepository {

    private final DataStore dataStore;

    public UserSearch save(UserSearch search) {
        if (search.getId() == null) {
            search.setId(dataStore.generateUserSearchId());
            dataStore.getUserSearches().add(search);
        }
        dataStore.saveData();
        return search;
    }
}
