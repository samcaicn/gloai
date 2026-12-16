package sun.security.provider.certpath;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AdjacencyList {
    private List<List<Vertex>> mOrigList;
    private ArrayList<BuildStep> mStepList = new ArrayList<>();

    public AdjacencyList(List<List<Vertex>> list) {
        this.mOrigList = list;
        buildList(list, 0, null);
    }

    public Iterator<BuildStep> iterator() {
        return Collections.unmodifiableList(this.mStepList).iterator();
    }

    private boolean buildList(List<List<Vertex>> theList, int index, BuildStep follow) {
        List<Vertex> l = theList.get(index);
        boolean allNegOne = true;
        boolean allXcps = true;
        for (Vertex v : l) {
            if (v.getIndex() != -1) {
                if (theList.get(v.getIndex()).size() != 0) {
                    allNegOne = false;
                }
            } else if (v.getThrowable() == null) {
                allXcps = false;
            }
            this.mStepList.add(new BuildStep(v, 1));
        }
        if (allNegOne) {
            if (allXcps) {
                if (follow == null) {
                    this.mStepList.add(new BuildStep(null, 4));
                } else {
                    this.mStepList.add(new BuildStep(follow.getVertex(), 2));
                }
                return false;
            }
            List<Vertex> possibles = new ArrayList<>();
            for (Vertex v2 : l) {
                if (v2.getThrowable() == null) {
                    possibles.add(v2);
                }
            }
            if (possibles.size() == 1) {
                this.mStepList.add(new BuildStep(possibles.get(0), 5));
            } else {
                this.mStepList.add(new BuildStep(possibles.get(0), 5));
            }
            return true;
        }
        boolean success = false;
        for (Vertex v3 : l) {
            if (v3.getIndex() != -1 && theList.get(v3.getIndex()).size() != 0) {
                BuildStep bs = new BuildStep(v3, 3);
                this.mStepList.add(bs);
                success = buildList(theList, v3.getIndex(), bs);
            }
        }
        if (success) {
            return true;
        }
        if (follow == null) {
            this.mStepList.add(new BuildStep(null, 4));
        } else {
            this.mStepList.add(new BuildStep(follow.getVertex(), 2));
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[\n");
        int i = 0;
        for (List<Vertex> l : this.mOrigList) {
            int i2 = i + 1;
            sb.append("LinkedList[").append(i).append("]:\n");
            for (Vertex step : l) {
                sb.append(step.toString()).append("\n");
            }
            i = i2;
        }
        sb.append("]\n");
        return sb.toString();
    }
}
