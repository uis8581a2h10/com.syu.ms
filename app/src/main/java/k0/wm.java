package k0;

/* JADX INFO: loaded from: classes2.dex */
public class wm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11810c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11811d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 == 125 && (bArr[i2 + 2] & 255) == 1) {
                int i4 = i2 + 3;
                l0.c0.a((bArr[i4] >> 3) & 1, (bArr[i4] >> 4) & 1, 0);
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i4] & 255}, null, null);
                return;
            }
            return;
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f11810c = b3 & 255;
        int i5 = 0;
        while (true) {
            iArr = this.f11811d;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = this.f11810c;
            if (i6 == iArr[i5][0]) {
                if (i6 == 0) {
                    break;
                }
                this.f11809b = i5;
                break;
            }
            i5++;
        }
        if (this.f11810c != 9) {
            int i7 = b4 & 255;
            if (i7 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                    return;
                }
                return;
            } else {
                if (i7 == 0) {
                    int i8 = this.f11809b;
                    if (i8 < iArr.length && i8 != 255) {
                        l0.b0.l0(iArr[i8][1], 1);
                    }
                    this.f11809b = 255;
                    return;
                }
                return;
            }
        }
        if ((b4 & 255) == 1) {
            int i9 = h0.c.E;
            if (i9 != 3) {
                if (i9 == 4) {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                    return;
                } else if (i9 != 5) {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                    return;
                }
            }
            l0.b0.l0(26, 0);
            l0.b0.l0(26, 1);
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
