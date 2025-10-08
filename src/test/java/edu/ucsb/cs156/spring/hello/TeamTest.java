package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void defaultConstructor_creates_empty_team() {
        Team t = new Team();
        assertEquals("", t.getName());
        assertEquals(0, t.getMembers().size());
    }

    @Test
    public void addMember_adds_member_to_team() {
        team.addMember("A");
        assertEquals(1, team.getMembers().size());
        assertEquals("A", team.getMembers().get(0));
    }

    @Test
    public void getMembers_returns_correct_members() {
        team.addMember("A");
        team.addMember("B");
        ArrayList<String> members = team.getMembers();
        assertEquals(2, members.size());
        assertEquals("A", members.get(0));
        assertEquals("B", members.get(1));
    }

    @Test
    public void setName_changes_team_name() {
        team.setName("new-name");
        assertEquals("new-name", team.getName());
    }

    @Test
    public void setMembers_changes_team_members() {
        ArrayList<String> newMembers = new ArrayList<>();
        newMembers.add("C");
        newMembers.add("D");
        team.setMembers(newMembers);
        assertEquals(2, team.getMembers().size());
        assertEquals("C", team.getMembers().get(0));
        assertEquals("D", team.getMembers().get(1));
    }

    @Test
    public void equals_returns_true_for_same_object() {
        assertTrue(team.equals(team));
    }

    @Test
    public void equals_returns_false_for_non_team_object() {
        assertFalse(team.equals("not a team"));
    }

    @Test
    public void equals_returns_true_for_teams_with_same_name_and_members() {
        ArrayList<String> members1 = new ArrayList<>();
        members1.add("A");

        Team t1 = new Team("test");
        t1.setMembers(members1);

        Team t2 = new Team("test");
        t2.setMembers(members1);

        assertTrue(t1.equals(t2));
    }

    @Test
    public void equals_returns_false_for_teams_with_same_name_different_members() {
        ArrayList<String> members1 = new ArrayList<>();
        members1.add("A");

        ArrayList<String> members2 = new ArrayList<>();
        members2.add("B");

        Team t1 = new Team("test");
        t1.setMembers(members1);

        Team t2 = new Team("test");
        t2.setMembers(members2);

        assertFalse(t1.equals(t2));
    }

    @Test
    public void equals_returns_false_for_teams_with_different_name_same_members() {
        ArrayList<String> members1 = new ArrayList<>();
        members1.add("A");

        Team t1 = new Team("test");
        t1.setMembers(members1);

        Team t2 = new Team("test2");
        t2.setMembers(members1);

        assertFalse(t1.equals(t2));
    }

    @Test
    public void equals_returns_false_for_teams_with_different_name_and_members() {
        ArrayList<String> members1 = new ArrayList<>();
        members1.add("A");

        ArrayList<String> members2 = new ArrayList<>();
        members2.add("B");

        Team t1 = new Team("test");
        t1.setMembers(members1);

        Team t2 = new Team("test2");
        t2.setMembers(members2);

        assertFalse(t1.equals(t2));
    }

    @Test
    public void hashCode_returns_consistent_value() {
        int hash1 = team.hashCode();
        int hash2 = team.hashCode();
        assertEquals(hash1, hash2);
    }

    @Test
    public void hashCode_returns_correct_value() {
        int expectedHashCode = team.getName().hashCode() | team.getMembers().hashCode();
        assertEquals(expectedHashCode, team.hashCode());
    }

    @Test
    public void hashCode_value_is_not_zero() {
        Team t = new Team("test");
        assertFalse(t.hashCode() == 0);
    }

    @Test
    public void toString_includes_members() {
        team.addMember("A");
        team.addMember("B");
        assertEquals("Team(name=test-team, members=[A, B])", team.toString());
    }

}
