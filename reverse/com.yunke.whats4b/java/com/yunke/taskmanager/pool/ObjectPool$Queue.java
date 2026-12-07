package com.yunke.taskmanager.pool;
 class ObjectPool$Queue {
    int classId;
    int hitCount;
    java.util.LinkedList list;
    int missCount;
    int size;

    public ObjectPool$Queue(Class p1)
    {
        this.classId = System.identityHashCode(p1);
        this.list = new java.util.LinkedList();
        this.size = 8;
        return;
    }

    private void grade()
    {
        int v0_0 = this.size;
        int v1_0 = this.missCount;
        if (v1_0 != 0) {
            int v3_2 = this.hitCount;
            float v4_3 = ((((float) v3_2) * 1065353216) / ((float) v1_0));
            if (v4_3 >= 1056964608) {
                if (v4_3 >= 1065353216) {
                    if (v4_3 <= 1086324736) {
                        if (v4_3 <= 1092616192) {
                            if (v1_0 >= 50) {
                                if (v1_0 >= 500) {
                                    if (v1_0 >= 1500) {
                                        this.size = (v0_0 << 1);
                                    } else {
                                        this.size = (v0_0 + (v0_0 >> 1));
                                    }
                                } else {
                                    this.size = (v0_0 + (v0_0 >> 2));
                                }
                            } else {
                                if (v3_2 < v0_0) {
                                    this.size = (v0_0 - (v0_0 >> 2));
                                }
                            }
                        } else {
                            this.size = (v0_0 >> 1);
                        }
                    } else {
                        this.size = (v0_0 - (v0_0 >> 2));
                    }
                } else {
                    this.size = (v0_0 + (v0_0 >> 2));
                }
            } else {
                this.size = (v0_0 << 1);
            }
        } else {
            this.size = (v0_0 - (v0_0 >> 2));
        }
        int v0_10 = this.size;
        if (v0_10 <= 50) {
            if (v0_10 < 2) {
                this.size = 2;
            }
        } else {
            this.size = 50;
        }
        return;
    }

    public boolean clean()
    {
        int v0_0 = this.list;
        if (v0_0 != 0) {
            int v0_6 = v0_0.size();
            this.grade();
            this.hitCount = 0;
            this.missCount = 0;
            if (v0_6 <= this.size) {
                return 0;
            }
            try {
                while (this.list.size() > this.size) {
                    this.list.pollFirst();
                }
            } catch (int v0_5) {
                throw v0_5;
            }
            return 1;
        }
        return 0;
    }

    public Object poll()
    {
        if (this.list == null) {
            try {
                if (this.list != null) {
                } else {
                    this.list = new java.util.LinkedList();
                    return 0;
                }
            } catch (Throwable v0_5) {
                throw v0_5;
            }
        }
        Throwable v0_7 = this.list.poll();
        if (v0_7 == null) {
            this.missCount = (this.missCount + 1);
        } else {
            this.hitCount = (this.hitCount + 1);
        }
        return v0_7;
    }

    public void put(Object p3)
    {
        try {
            if (this.list == null) {
                this.list = new java.util.LinkedList();
            }
        } catch (Throwable v3_1) {
            throw v3_1;
        }
        if (this.list.size() < this.size) {
            this.list.addLast(p3);
        }
        return;
    }
}
