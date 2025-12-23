package Models;

import java.util.ArrayList;

public class Question extends Subject{
    ArrayList<String> Questions;

    public Question(String subject, ArrayList<String> questions) {
        super(subject);
        Questions = questions;
    }

    public ArrayList<String> getQuestions() {
        return Questions;
    }

    public void setQuestions(ArrayList<String> questions) {
        Questions = questions;
    }
}
