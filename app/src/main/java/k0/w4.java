package k0;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class w4 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11561c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11562d = {new int[]{1, 22}, new int[]{2, 24}, new int[]{3, 53}, new int[]{4, 12}, new int[]{5, 5}, new int[]{6, 11}, new int[]{7, -1}, new int[]{8, 34}, new int[]{9, 35}, new int[]{10, 32}, new int[]{11, 33}, new int[]{12, 29}, new int[]{13, 3}, new int[]{14, 4}, new int[]{15, 25}, new int[]{16, 29}, new int[]{17, 38}, new int[]{18, 40}, new int[]{19, 41}, new int[]{20, 42}, new int[]{21, 43}, new int[]{22, 44}, new int[]{23, 45}, new int[]{24, 46}, new int[]{25, 47}, new int[]{26, 48}, new int[]{27, 49}, new int[]{28, 50}, new int[]{29, 51}, new int[]{30, 1}, new int[]{31, 39}, new int[]{32, 18}, new int[]{33, 29}, new int[]{34, 7}, new int[]{35, 8}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11563e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11570l;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w4.this.f11570l = u0.b.f17301a0;
            w4.this.c3();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        z.k.s(227, 2, 36, 5, 3);
        u0.c.f17381m.a(this.f11563e, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        if (b2 == 49) {
            st.z0(10, (bArr[i2 + 2] >> 6) & 1);
            int i7 = i2 + 3;
            st.z0(65, (bArr[i7] >> 7) & 1);
            st.z0(12, (bArr[i7] >> 4) & 1);
            st.z0(13, (bArr[i7] >> 3) & 1);
            st.z0(11, (bArr[i7] >> 0) & 1);
            byte b3 = bArr[i2 + 6];
            if (b3 == 3) {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            } else if (b3 == 6) {
                i4 = 0;
                i6 = 0;
                i5 = 1;
            } else if (b3 != 11) {
                i4 = 0;
                i5 = 0;
                i6 = 0;
            } else {
                i5 = 0;
                i6 = 0;
                i4 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i5);
            st.z0(20, i6);
            st.z0(21, bArr[i2 + 7] & 255);
            int i8 = i2 + 8;
            if ((bArr[i8] & 255) == 254) {
                st.z0(27, -2);
                return;
            } else {
                if ((bArr[i8] & 255) == 255) {
                    st.z0(27, -3);
                    return;
                }
                st.z0(27, bArr[i8] & 255);
            }
        }
        switch (b2) {
            case 114:
                int i9 = i2 + 4;
                if (bArr[i9] == 7) {
                    o1.u.y();
                }
                if (pt.a()) {
                    this.f11561c = bArr[i9] & 255;
                    int i10 = 0;
                    while (true) {
                        iArr = this.f11562d;
                        if (i10 < iArr.length) {
                            int i11 = this.f11561c;
                            if (i11 != iArr[i10][0]) {
                                i10++;
                            } else if (i11 != 0) {
                                this.f11560b = i10;
                            }
                        }
                    }
                    if (this.f11561c == 0) {
                        int i12 = this.f11560b;
                        if (i12 < iArr.length && i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                        this.f11560b = 255;
                    } else if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 0);
                    }
                }
                break;
            case 115:
                byte b4 = bArr[i2 + 9];
                if ((b4 & 1) != 0) {
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (b4 >> 6) & 1);
                        st.z0(2, (b4 >> 7) & 1);
                    } else {
                        st.z0(1, (b4 >> 7) & 1);
                        st.z0(2, (b4 >> 6) & 1);
                    }
                    st.z0(3, (b4 >> 5) & 1);
                    st.z0(4, (b4 >> 4) & 1);
                    st.z0(5, (b4 >> 3) & 1);
                }
                break;
            case 116:
                st.z0(98, bArr[i2 + 2]);
                st.z0(99, bArr[i2 + 3]);
                st.z0(100, bArr[i2 + 4]);
                st.z0(101, bArr[i2 + 5]);
                st.z0(102, bArr[i2 + 6]);
                st.z0(103, bArr[i2 + 7]);
                st.z0(104, bArr[i2 + 8]);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11563e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 105) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 1:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11564f = iArr[0];
                    c3();
                    break;
                }
                break;
            case 2:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11565g = iArr[0];
                    c3();
                    break;
                }
                break;
            case 3:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11566h = iArr[0];
                    c3();
                    break;
                }
                break;
            case 4:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11567i = iArr[0];
                    c3();
                    break;
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11568j = iArr[0];
                    c3();
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11569k = iArr[0];
                    c3();
                    break;
                }
                break;
            case 7:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    this.f11570l = iArr[0];
                    c3();
                    break;
                }
                break;
        }
    }

    public final void c3() {
        int i2 = (this.f11564f << 4) | 0 | (this.f11565g << 3) | (this.f11566h << 2) | (this.f11567i << 1) | (this.f11568j << 0);
        int i3 = o0.e.f16773h;
        this.f11569k = i3;
        z.k.s(227, 4, -94, (byte) i2, (byte) ((i3 << 1) | 0 | (this.f11570l << 0)), 0, 0);
    }
}
