package com.beemail;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

@Test
     void isAppRunning_firstInstance (){

    //Assign
    App instance = App.getInstance();


    //Assert
    assertNotNull(instance);
    }

@Test
void isAppRunning_multipleInstances () {
    //Assign
    App firstInstance = App.getInstance();
    App secondInstance = App.getInstance();

    //Assert
    assertSame(firstInstance, secondInstance);

}



}
