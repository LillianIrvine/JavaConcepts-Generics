/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lilly
 */
public class BobCat extends Animal{
    int maxJump;
    
    public BobCat(String nanme, int maxJump){
        super(name);
        this.maxJump = maxJump;
    }

    @Override
    public void speak() {
        System.out.println("BobCat speak and punce" + maxJump);
        // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
