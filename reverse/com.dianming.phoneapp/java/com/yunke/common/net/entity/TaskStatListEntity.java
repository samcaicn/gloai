package com.yunke.common.net.entity;
public final class TaskStatListEntity implements x2.b {
    private com.yunke.common.net.entity.TaskStatPageEntity pendingHandleList;
    private com.yunke.common.net.entity.TaskStatPageEntity todayCompletedList;
    private com.yunke.common.net.entity.TaskStatPageEntity todayTodoList;

    public TaskStatListEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TaskStatListEntity(com.yunke.common.net.entity.TaskStatPageEntity p1, com.yunke.common.net.entity.TaskStatPageEntity p2, com.yunke.common.net.entity.TaskStatPageEntity p3)
    {
        this.pendingHandleList = p1;
        this.todayTodoList = p2;
        this.todayCompletedList = p3;
        return;
    }

    public synthetic TaskStatListEntity(com.yunke.common.net.entity.TaskStatPageEntity p2, com.yunke.common.net.entity.TaskStatPageEntity p3, com.yunke.common.net.entity.TaskStatPageEntity p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TaskStatListEntity copy$default(com.yunke.common.net.entity.TaskStatListEntity p0, com.yunke.common.net.entity.TaskStatPageEntity p1, com.yunke.common.net.entity.TaskStatPageEntity p2, com.yunke.common.net.entity.TaskStatPageEntity p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.pendingHandleList;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.todayTodoList;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.todayCompletedList;
        }
        return p0.copy(p1, p2, p3);
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity component1()
    {
        return this.pendingHandleList;
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity component2()
    {
        return this.todayTodoList;
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity component3()
    {
        return this.todayCompletedList;
    }

    public final com.yunke.common.net.entity.TaskStatListEntity copy(com.yunke.common.net.entity.TaskStatPageEntity p2, com.yunke.common.net.entity.TaskStatPageEntity p3, com.yunke.common.net.entity.TaskStatPageEntity p4)
    {
        return new com.yunke.common.net.entity.TaskStatListEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TaskStatListEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pendingHandleList, ((com.yunke.common.net.entity.TaskStatListEntity) p5).pendingHandleList)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.todayTodoList, ((com.yunke.common.net.entity.TaskStatListEntity) p5).todayTodoList)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.todayCompletedList, ((com.yunke.common.net.entity.TaskStatListEntity) p5).todayCompletedList)) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity getPendingHandleList()
    {
        return this.pendingHandleList;
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity getTodayCompletedList()
    {
        return this.todayCompletedList;
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity getTodayTodoList()
    {
        return this.todayTodoList;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.pendingHandleList;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        com.yunke.common.net.entity.TaskStatPageEntity v2_0;
        int v0_5 = (v0_4 * 31);
        com.yunke.common.net.entity.TaskStatPageEntity v2_2 = this.todayTodoList;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        com.yunke.common.net.entity.TaskStatPageEntity v2_1 = this.todayCompletedList;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public final void setPendingHandleList(com.yunke.common.net.entity.TaskStatPageEntity p1)
    {
        this.pendingHandleList = p1;
        return;
    }

    public final void setTodayCompletedList(com.yunke.common.net.entity.TaskStatPageEntity p1)
    {
        this.todayCompletedList = p1;
        return;
    }

    public final void setTodayTodoList(com.yunke.common.net.entity.TaskStatPageEntity p1)
    {
        this.todayTodoList = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TaskStatListEntity(pendingHandleList=");
        v0_1.append(this.pendingHandleList);
        v0_1.append(", todayTodoList=");
        v0_1.append(this.todayTodoList);
        v0_1.append(", todayCompletedList=");
        v0_1.append(this.todayCompletedList);
        v0_1.append(41);
        return v0_1.toString();
    }
}
