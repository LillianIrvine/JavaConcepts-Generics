
import java.util.LinkedList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lilly
 */
public class ImplInterface<T> implements Containment<T> {
    T[] arrayRef;

    public ImplInterface(T[] arrayRef) {
        this.arrayRef = arrayRef;
    }
    
    @Override
    public boolean contains(T t) {
    for(T x: arrayRef)
        if(x.equals(t))
          return true; 
    return false;
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
//wildcard
List<?> intList = new arrayList<Integer>();
//intList.add(2); //can only access intList, not modify it
//bounded wildcard
List<? extends Number> lst = new ArrayList<Float>();
//lst.add(10.0f); //can not do this, can only read
List<? super Number> ls = new LinkedList<Object>();


    
}
