package com.example.spring_lab3_notifications.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

class SpyTest {

    @Test
    void shouldUseSpy() {

        List<String> list = new ArrayList<>();

        List<String> spyList = spy(list);

        spyList.add("Spring");

        verify(spyList).add("Spring");
    }
}