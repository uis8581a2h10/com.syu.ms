package k0;

/* JADX INFO: loaded from: classes2.dex */
public class ua extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10962c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10963d = {new int[]{1, 12}, new int[]{2, 2}, new int[]{3, 18}, new int[]{4, 4}, new int[]{5, 3}, new int[]{6, 21}, new int[]{7, 38}, new int[]{8, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10964e = 0;

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 112) {
            if (b2 == 113 && pt.a()) {
                int i4 = bArr[i2 + 2] & 3;
                if (i4 == 1) {
                    u0.d.L1();
                } else if (i4 == 2) {
                    u0.d.x1();
                }
                this.f10964e = bArr[i2 + 3] & 255;
                return;
            }
            return;
        }
        if (pt.a()) {
            this.f10962c = bArr[i2 + 2] & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f10963d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f10962c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f10961b = i5;
                    break;
                }
                i5++;
            }
            if (this.f10962c != 0) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                }
            } else {
                int i7 = this.f10961b;
                if (i7 < iArr.length && i7 != 255) {
                    l0.b0.l0(iArr[i7][1], 1);
                }
                this.f10961b = 255;
            }
        }
    }

    @Override // k0.nt
    public void W2() {
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
