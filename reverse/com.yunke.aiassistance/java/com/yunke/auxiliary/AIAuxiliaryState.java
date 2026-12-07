package com.yunke.auxiliary;
public final class AIAuxiliaryState {
    public static final com.yunke.auxiliary.AIAuxiliaryState INSTANCE;
    private static final androidx.lifecycle.MutableLiveData _totalSwitchLD;
    private static final androidx.lifecycle.MutableLiveData totalSwitchLD;

    static AIAuxiliaryState()
    {
        com.yunke.auxiliary.AIAuxiliaryState.INSTANCE = new com.yunke.auxiliary.AIAuxiliaryState();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        com.yunke.auxiliary.AIAuxiliaryState._totalSwitchLD = v0_3;
        com.yunke.auxiliary.AIAuxiliaryState.totalSwitchLD = v0_3;
        return;
    }

    private AIAuxiliaryState()
    {
        return;
    }

    public final androidx.lifecycle.MutableLiveData getTotalSwitchLD()
    {
        return com.yunke.auxiliary.AIAuxiliaryState.totalSwitchLD;
    }

    public final void updateTotalSwitch(boolean p2)
    {
        com.yunke.auxiliary.AIAuxiliaryState._totalSwitchLD.postValue(Boolean.valueOf(p2));
        return;
    }
}
