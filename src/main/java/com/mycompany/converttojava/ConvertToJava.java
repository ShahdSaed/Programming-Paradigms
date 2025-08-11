/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.converttojava;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 *
 * @author Shahd
 */




public class ConvertToJava {
    //-2-
    //Function as arguments (JS)
    //function register(name, callback) {
        // some logic here
        //callback(name + '@domain.com');
    //}
    //function sendWelcomeMail(mail) {
        //console.log('MAILING ' + mail);
    //}
    //register('hany', sendWelcomeMail);


    //Function as arguments (Java)
    static void register(String name, Consumer<String> callback) {
        //some logic here
        callback.accept(name + "domain.com");
    }
    
    //-3-
    //Function as a return type (JS)
    //function multiplyBy(x) {
    //Return function
        //return function(y) {
            //return x * y;
        //};
    //}
    
    //Function as a return type (Java)
    static Function<Integer, Integer> multiplyBy(int x) {
        return y -> x * y;
    }
    
    
    public static void main(String[] args) {
        //-1-
        //Assigning functions to variables (JS)
        //Assign functionconst add = (a, b) => a + b;
        //Use function
        //console.log(add(3, 4));

        //Assigning functions to variables (Java)
        BiFunction<Integer, Integer, Integer> add= (a, b) -> a + b;
        //Use function
        System.out.println(add.apply(3, 4));
        
        //Function as arguments (Java)
        //Use function
        Consumer<String> sendWelcomeMail = mail ->System.out.println("MAILING " + mail);
        register("hany", sendWelcomeMail);
        
        //Function as a return type (Java)
        //Use function
        Function<Integer, Integer> doubleNumber = multiplyBy(2);
        Function<Integer, Integer> tripleNumber = multiplyBy(3);
        System.out.println(doubleNumber.apply(4));
        System.out.println(tripleNumber.apply(4));
        System.out.println(multiplyBy(5).apply(6));
    }
}
