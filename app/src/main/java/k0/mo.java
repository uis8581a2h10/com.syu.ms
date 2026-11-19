package k0;

/* JADX INFO: loaded from: classes2.dex */
public class mo extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8129c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8130d = {new int[]{17, 8}, new int[]{34, 2}, new int[]{51, 18}, new int[]{33, 7}, new int[]{49, 12}, new int[]{65, 16}, new int[]{136, 3}, new int[]{153, 4}};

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
        otVar.f8838o = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        if (bArr[i2] != 104) {
            return;
        }
        byte b2 = bArr[i2 + 2];
        byte b3 = bArr[i2 + 3];
        this.f8129c = b2 & 255;
        int i4 = 0;
        while (true) {
            iArr = this.f8130d;
            if (i4 >= iArr.length) {
                break;
            }
            int i5 = this.f8129c;
            if (i5 == iArr[i4][0]) {
                if (i5 == 0) {
                    break;
                }
                this.f8128b = i4;
                break;
            }
            i4++;
        }
        int i6 = this.f8129c;
        if (i6 == 49) {
            if ((b3 & 255) == 1) {
                int i7 = h0.c.E;
                if (i7 != 3) {
                    if (i7 == 4) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    } else if (i7 != 5) {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                        return;
                    }
                }
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
                return;
            }
            return;
        }
        if (i6 == 51) {
            if ((b3 & 255) == 1) {
                if (pt.f9195c == 51) {
                    l0.b0.l0(24, 0);
                    l0.b0.l0(24, 1);
                    return;
                }
                int i8 = h0.c.E;
                if (i8 == 3 || i8 == 5) {
                    l0.b0.l0(26, 0);
                    l0.b0.l0(26, 1);
                    return;
                } else {
                    l0.b0.l0(18, 0);
                    l0.b0.l0(18, 1);
                    return;
                }
            }
            return;
        }
        if (i6 == 65) {
            if ((b3 & 255) == 1) {
                if (u0.b.D != 1) {
                    l0.b0.l0(16, 0);
                    l0.b0.l0(16, 1);
                    return;
                } else {
                    l0.b0.l0(39, 0);
                    l0.b0.l0(39, 1);
                    return;
                }
            }
            return;
        }
        int i9 = b3 & 255;
        if (i9 == 1) {
            if (i4 < iArr.length) {
                l0.b0.l0(iArr[i4][1], 0);
            }
        } else if (i9 == 0) {
            int i10 = this.f8128b;
            if (i10 < iArr.length && i10 != 255) {
                l0.b0.l0(iArr[i10][1], 1);
            }
            this.f8128b = 255;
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
