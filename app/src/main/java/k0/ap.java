package k0;

/* JADX INFO: loaded from: classes2.dex */
public class ap extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3421c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3422d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 0}, new int[]{6, 1}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 12}, new int[]{12, 7}, new int[]{13, 8}, new int[]{14, 31}, new int[]{15, 30}};

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 != 32) {
            if (b2 != 40) {
                if (b2 != 48) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            int i4 = bArr[i2 + 2] & 255;
            int i5 = bArr[i2 + 3] & 255;
            st.z0(10, (i4 >> 7) & 1);
            st.z0(12, (i4 >> 5) & 1);
            st.z0(65, (i4 >> 1) & 1);
            st.z0(18, (i5 >> 7) & 1);
            st.z0(19, (i5 >> 6) & 1);
            st.z0(20, (i5 >> 5) & 1);
            st.z0(49, (i5 >> 4) & 1);
            st.z0(13, (i5 >> 3) & 1);
            st.z0(21, i5 & 7);
            int i6 = bArr[i2 + 4] & 255;
            if (i6 == 0) {
                st.z0(27, -2);
                return;
            } else if (i6 == 255) {
                st.z0(27, -3);
                return;
            } else {
                st.z0(27, i6);
                return;
            }
        }
        byte b3 = bArr[i2 + 2];
        byte b4 = bArr[i2 + 3];
        this.f3421c = b3 & 255;
        int i7 = 0;
        while (true) {
            iArr = this.f3422d;
            if (i7 >= iArr.length) {
                break;
            }
            int i8 = this.f3421c;
            if (i8 == iArr[i7][0]) {
                if (i8 == 0) {
                    break;
                }
                this.f3420b = i7;
                break;
            }
            i7++;
        }
        switch (this.f3421c) {
            case 12:
                for (int i9 = 0; i9 < (b4 & 255); i9++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
                break;
            case 13:
                for (int i10 = 0; i10 < (b4 & 255); i10++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
                break;
            case 14:
                for (int i11 = 0; i11 < (b4 & 255); i11++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                break;
            case 15:
                for (int i12 = 0; i12 < (b4 & 255); i12++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                break;
            default:
                int i13 = b4 & 255;
                if (i13 == 1) {
                    if (i7 < iArr.length) {
                        l0.b0.l0(iArr[i7][1], 0);
                    }
                } else if (i13 == 0) {
                    int i14 = this.f3420b;
                    if (i14 < iArr.length && i14 != 255) {
                        l0.b0.l0(iArr[i14][1], 1);
                    }
                    this.f3420b = 255;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 224, 1, iArr[0]);
    }
}
