package util;

import javax.servlet.http.HttpSession;
import java.util.HashMap;

public class SessionRegistry {

    private static HashMap<Integer, HttpSession> sessions = new HashMap<>();

    public static void addSession(int userId, HttpSession session) {
        sessions.put(userId, session);
    }

    public static void removeSession(int userId) {
        sessions.remove(userId);
    }

    public static HttpSession getSession(int userId) {
        return sessions.get(userId);
    }
}
