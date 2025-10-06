package org.nicolas;


public class Main {
    public static void main(String[] args) {
        GitHubClient client = new GitHubClient();

        try {
            String json = client.fetchEventsJson("nicolasdonada");
            System.out.println(json);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}