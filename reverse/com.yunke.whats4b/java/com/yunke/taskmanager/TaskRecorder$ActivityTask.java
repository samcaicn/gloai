package com.yunke.taskmanager;
 class TaskRecorder$ActivityTask {
    java.util.LinkedList list;

    TaskRecorder$ActivityTask()
    {
        this.list = new java.util.LinkedList();
        return;
    }

    public void addTaskId(int p2)
    {
        this.list.add(Integer.valueOf(p2));
        return;
    }

    public void removeAll()
    {
        if (!this.list.isEmpty()) {
            java.util.LinkedList v0_5 = this.list.iterator();
            while (v0_5.hasNext()) {
                com.yunke.taskmanager.TM.cancelTaskById(((Integer) v0_5.next()).intValue());
            }
            com.yunke.taskmanager.TaskRecorder.deleteRecords(this.list);
            com.yunke.taskmanager.TaskRecorder.unbindEventTask(this.list);
        }
        return;
    }
}
