package com.yunke.dispatcher.api.assist.model;
public final class IGestureDescription$Builder {
    private final java.util.List mStrokes;

    public IGestureDescription$Builder()
    {
        this.mStrokes = new java.util.ArrayList();
        return;
    }

    private long getTotalDuration()
    {
        long v0_1 = this.mStrokes.iterator();
        long v1 = -9223372036854775808;
        while (v0_1.hasNext()) {
            long v3_1 = ((com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription) v0_1.next());
            v1 = Math.max(v1, (com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription.a(v3_1) + v3_1.getDuration()));
        }
        return Math.max(v1, 0);
    }

    public com.yunke.dispatcher.api.assist.model.IGestureDescription$Builder addStroke(com.yunke.dispatcher.api.assist.model.IGestureDescription$StrokeDescription p5)
    {
        if (this.mStrokes.size() >= 20) {
            throw new IllegalStateException("Attempting to add too many strokes to a gesture");
        } else {
            this.mStrokes.add(p5);
            if (this.getTotalDuration() > 60000) {
                this.mStrokes.remove(p5);
                throw new IllegalStateException("Gesture would exceed maximum duration with new stroke");
            } else {
                return this;
            }
        }
    }

    public com.yunke.dispatcher.api.assist.model.IGestureDescription build()
    {
        if (this.mStrokes.isEmpty()) {
            throw new IllegalStateException("Gestures must have at least one stroke");
        } else {
            return new com.yunke.dispatcher.api.assist.model.IGestureDescription(new java.util.ArrayList(this.mStrokes), 0);
        }
    }
}
