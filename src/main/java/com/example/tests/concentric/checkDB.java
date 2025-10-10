package com.example.tests.concentric;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class checkDB {
    /**
     * This question was all about equals and hashcode
     * @param args
     */
    public static void main(String[] args) {
        List<User> dbUsers = new ArrayList();
        List<User> newUsers = new ArrayList();
        User u = new User(0, "0", "a", "b", LocalDate.now(), 1.0);
        dbUsers.add(u);
        LocalDate time = LocalDate.now();
        time = time.plusDays(1);
        dbUsers.add(new User(1, "1", "a", "b", time, 1.0));
        dbUsers.add(new User(2, "2", "a1", "b", time, 1.0));
        dbUsers.add(new User(2, "2", "a1", "b1", time, 1));
        newUsers.add(new User(0, "0", "a", "b2", LocalDate.now(), 1.0));
        newUsers.add(new User(1, "0", "a2", "b2", LocalDate.now(), 1.0));
        List<User>[] result = findModifyInserted(dbUsers, newUsers);
        System.out.println(result[0]);
        System.out.println(result[1]);

    }

    private static List<User>[] findModifyInserted(List<User> dbUsers, List<User> newUsers) {
        List<User> onlyInsertion = newUsers.stream()
                .filter(u -> !u.getId().equals("0"))
                .collect(Collectors.toList());
//        HashSet<User> setNewUsers = new HashSet(newUsers); //now this requries implementaion of hashcode in the class User
//        setNewUsers.removeAll(new HashSet(onlyInsertion));
        newUsers.removeAll(onlyInsertion);
        List<User> modifiedUsers = newUsers.stream().filter(u -> !isInDb(dbUsers, u)).collect(Collectors.toList());
        List<User>[] result = new List[2];
        result[0] = onlyInsertion;
        result[1] = modifiedUsers;
        return result;
    }

    public static boolean isInDb(List<User> dbUser, User u) {
        return dbUser.stream().anyMatch(dbu-> dbu.equals(u));
    }
}
