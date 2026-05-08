package com.example.cleannewsjetpack

import org.junit.Assert.*
import org.junit.Test



class HelperTest {
    val helper: Helper = Helper()

    @Test
    fun TestPalindrome(){
        var result = helper.isPalindrome("ollo")

        assertEquals(true,result)
    }

}