package org.apache.harmony.xml.dom;

import org.w3c.dom.EntityReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class EntityReferenceImpl extends LeafNodeImpl implements EntityReference {
    private String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EntityReferenceImpl(DocumentImpl document, String name) {
        super(document);
        this.name = name;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public String getNodeName() {
        return this.name;
    }

    @Override // org.apache.harmony.xml.dom.NodeImpl, org.w3c.dom.Node
    public short getNodeType() {
        return (short) 5;
    }
}
