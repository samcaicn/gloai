package com.yunke.taskmanager;
 class TaskDependentState {
    private int mSize;
    private int[] mTaskStates;
    int[] taskIds;

    public TaskDependentState(int p2, int[] p3)
    {
        int[] v0 = new int[p2];
        this.mTaskStates = v0;
        this.mSize = p2;
        this.taskIds = p3;
        return;
    }

    public void addDependant(int p5)
    {
        int v0 = this.mSize;
        int[] v1_0 = (v0 + 1);
        this.mSize = v1_0;
        int[] v2_0 = new int[v1_0];
        this.mTaskStates = v2_0;
        int[] v1_1 = new int[v1_0];
        System.arraycopy(this.taskIds, 0, v1_1, 0, v0);
        v1_1[v0] = p5;
        this.taskIds = v1_1;
        return;
    }

    boolean onTaskFinished(int p7)
    {
        int v0 = 0;
        int v1 = 0;
        int v2 = 0;
        try {
            while(true) {
                int[] v3_0 = this.mSize;
                v1++;
            }
            if (v2 == v3_0) {
                v0 = 1;
            }
            return v0;
        } catch (Throwable v7_1) {
            throw v7_1;
        }
        if (v1 < v3_0) {
            int[] v3_1 = this.mTaskStates;
            if (v3_1[v1] == 1) {
                v2++;
            } else {
                if (p7 == this.taskIds[v1]) {
                    v3_1[v1] = 1;
                }
            }
        }
    }
}
