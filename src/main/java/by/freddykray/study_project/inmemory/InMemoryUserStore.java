package by.freddykray.study_project.inmemory;

import by.freddykray.study_project.dto.UserRecord;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class InMemoryUserStore {
    private final Map<String, UserRecord> users = new ConcurrentHashMap<>();

    public boolean exists(String name) {
        return users.containsKey(name);
    }

    public void create(String username, String passwordHash) {
        UserRecord prev = users.putIfAbsent(username, new UserRecord(username, passwordHash));
        if (prev != null) {
            throw new IllegalStateException("User already exists");
        }
    }

    public UserRecord getOrNull(String username) {
        return users.get(username);
    }
}
