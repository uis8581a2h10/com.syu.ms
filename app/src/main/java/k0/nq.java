package k0;

/* JADX INFO: loaded from: classes2.dex */
public class nq extends nt {
    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
        if (b2 != 66) {
            if (b2 != 127) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
        } else {
            int i4 = i2 + 14;
            u0.d.R2(l0.c0.b1(bArr[i4] & 255));
            u0.d.S2(l0.c0.b1(bArr[i4] & 255));
            u0.d.T2(l0.c0.b1(bArr[i4] & 255));
            u0.d.U2(l0.c0.b1(bArr[i4] & 255));
            st.i(bArr[i2 + 15], bArr[i2 + 16], true, 8600);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
