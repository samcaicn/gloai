package com.yunke.material;
public final class IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2 implements com.yunke.material.dialog.IndividualMaterialMoreDialog$OnClickListener {
    final synthetic com.yunke.material.IndividualMaterialSearchActivity a;
    final synthetic int b;

    IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2(com.yunke.material.IndividualMaterialSearchActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        return;
    }

    public void onDelete()
    {
        new com.lxj.xpopup.XPopup$Builder(this.a).Z(1).r(new com.yunke.material.dialog.IndividualMaterialDeleteDialog(this.a).a0(new com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2$onDelete$1(this.a, this.b))).P();
        return;
    }
}
