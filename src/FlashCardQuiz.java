/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin PC
 */
public class FlashCardQuiz {
    private String question; // two faces face card
    private String answer;
    
    public FlashCardQuiz(String question, String answer) {
    this.question = question;
    this.answer = answer;    
    }
    
    public String getQuestion(){
    return question;
    }
    public String getAnswer(){
    return answer;
    }
}
