/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lilly
 * @param <T>
 */
public class BoxPrinter <T>{
    private T val;
    public BoxPrinter(T val){
        this.val = val;
    }

    @Override
    public String toString() {
        return "BoxPrinter{" + "val=" + val + '}';
    }

    public T getVal() {
        return val;
    }

    public void setVal(T val) {
        this.val = val;
    }
    
    
}
