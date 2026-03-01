package com.example.kabaddicounterapp



import android.R
import android.widget.TextView
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

public class ScoreViewModel: ViewModel() {
    private var _countA= MutableLiveData(0)
    val countA:LiveData<Int>
        get()=_countA

    private val _countB= MutableLiveData(0)
    val countB: LiveData<Int>
        get() = _countB

    public fun incA1( )
    {
        _countA.value = _countA.value?.plus(1)
    }
    fun incA2()
    {
        _countA.value = _countA.value?.plus(2)

    }
    public fun incB1( )
    {
        _countB.value = _countB.value?.plus(1)
    }
    fun incB2()
    {
        _countB.value = _countB.value?.plus(2)
    }
    fun reset(){
        _countA.value=0
        _countB.value=0
    }

}
