package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Gavin C.", Developer.getName());
    }
    @Test
    public void getGithubId_returns_correct_ID() {
        assertEquals("gavincao2023",Developer.getGithubId());
    }
    @Test
    public void getTeam_returns_team_with_correct_name() {
        Team  t = Developer.getTeam();
        assertEquals("f25-02", t.getName());
    }
    
    public static Team getTeam() {
        Team team = new Team("f25-02");
        team.addMember("Matt");
        team.addMember("Manny");
        team.addMember("Agam");
        team.addMember("Felipe");
        team.addMember("Jeffrey");
        team.addMember("Gavin");
        return team;
    }
    @Test
    public void getTeam_returns_team_with_correct_members() {
        Team  t = Developer.getTeam();
        assertTrue(t.getMembers().contains("Matt"),"Team should contain Matt");
        assertTrue(t.getMembers().contains("Manny"),"Team should contain Manny");
        assertTrue(t.getMembers().contains("Agam"),"Team should contain Agam");
        assertTrue(t.getMembers().contains("Felipe"),"Team should contain Felipe");
        assertTrue(t.getMembers().contains("Jeffrey"),"Team should contain Jeffrey");
        assertTrue(t.getMembers().contains("Gavin"),"Team should contain Gavin");
    }

}
