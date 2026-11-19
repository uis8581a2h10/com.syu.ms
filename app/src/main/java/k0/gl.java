package k0;

/* JADX INFO: loaded from: classes2.dex */
public class gl extends nt {
    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        byte b2 = bArr[i2];
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 1029) {
            return;
        }
        int iW = (iArr[1] * 255) / a.f.w();
        int i3 = (iArr[2] * 255) / a.f.i();
        if (T2(iArr, 2) && iArr[0] == 0) {
            z.k.s(227, 112, iW & 255, i3 & 255);
        }
    }
}
