package n0;

/* JADX INFO: loaded from: classes2.dex */
public class w3 extends c3 {
    @Override // n0.c3, n0.a, n0.d4
    public void L3() {
        super.L3();
        k4.f16509c = "XYZ";
        m1.a.f13559d = 312;
    }

    @Override // n0.c3, n0.d4
    public boolean S3(String str) {
        boolean z2 = (!m3() || "NOR".equals(k4.f16509c) || "BUG".equals(k4.f16509c) || str.contains("YIN") || str.contains(k4.f16509c)) ? false : true;
        if (!z2) {
            z.k.s(1, 0, 52);
        }
        return z2;
    }
}
