package k0;

import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class gm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5745c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5746d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 2}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 5}, new int[]{10, 6}, new int[]{11, 25}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f5747e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f5748f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f5749g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 != 1) {
                z.k.s(227, 192, 8, 0, 0, 0, 0, 0, 0, 0, 0);
            } else {
                l0.b0.b(gm.this.f5749g);
                gm.this.f5747e = (byte) 5;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gm gmVar = gm.this;
            byte b2 = (byte) (gmVar.f5747e - 1);
            gmVar.f5747e = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(gmVar.f5749g);
                gm.this.f5747e = (byte) 5;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f8513a.f8840q = 0;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8824a = new String[]{"com.syu.canbus"};
        } else {
            this.f8513a.f8824a = null;
        }
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        u0.c.f17381m.a(this.f5748f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == -1) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 41) {
            int i7 = i2 + 3;
            int i8 = i2 + 2;
            if ((((bArr[i7] << 8) & 65280) | (bArr[i8] & 255)) == 32768) {
                st.i(0, 0, true, 6580);
                return;
            } else {
                st.i(bArr[i8], bArr[i7], false, 6580);
                return;
            }
        }
        if (b2 == 58) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 4) & 1);
                st.z0(2, (b3 >> 5) & 1);
            } else {
                st.z0(1, (b3 >> 5) & 1);
                st.z0(2, (b3 >> 4) & 1);
            }
            st.z0(3, (b3 >> 3) & 1);
            st.z0(4, (b3 >> 2) & 1);
            st.z0(5, (b3 >> 1) & 1);
            st.z0(0, (b3 >> 0) & 1);
            return;
        }
        if (b2 == 80) {
            st.z0(1032, ((bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280)) & 65535);
            return;
        }
        switch (b2) {
            case 32:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f5745c = b4 & 255;
                int i9 = 0;
                while (true) {
                    iArr = this.f5746d;
                    if (i9 < iArr.length) {
                        int i10 = this.f5745c;
                        if (i10 != iArr[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f5744b = i9;
                        }
                    }
                }
                int i11 = b5 & 255;
                if (i11 != 1) {
                    if (i11 == 0) {
                        int i12 = this.f5744b;
                        if (i12 < iArr.length && i12 != 255) {
                            l0.b0.l0(iArr[i12][1], 1);
                        }
                        this.f5744b = 255;
                    }
                } else if (i9 < iArr.length) {
                    l0.b0.l0(iArr[i9][1], 0);
                }
                break;
            case 33:
                int i13 = bArr[i2 + 2] & 255;
                int i14 = bArr[i2 + 3] & 255;
                int i15 = bArr[i2 + 4] & 255;
                int i16 = bArr[i2 + 5] & 255;
                st.z0(52, (i13 >> 6) & 1);
                st.z0(54, (i13 >> 5) & 1);
                st.z0(13, (i13 >> 4) & 1);
                st.z0(11, (i13 >> 3) & 1);
                st.z0(12, (i13 >> 2) & 1);
                st.z0(65, (i13 >> 1) & 1);
                st.z0(16, (i13 >> 0) & 1);
                st.z0(21, i14 & 255);
                if (i15 != 0) {
                    if (i15 == 1) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i15 == 2) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i15 == 3) {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                    } else if (i15 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                if (i16 == 0) {
                    st.z0(27, -2);
                } else if (i16 != 255) {
                    st.z0(27, i16);
                } else {
                    st.z0(27, -3);
                }
                break;
            case 34:
                u0.d.R2(l0.c0.K0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.K0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.K0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.K0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i17 = i2 + 2;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 3;
                int i20 = bArr[i19] & 255;
                int i21 = i2 + 4;
                int i22 = bArr[i21] & 255;
                int i23 = i2 + 5;
                int i24 = bArr[i23] & 255;
                if (i18 == 0 && i20 == 0 && i22 == 0 && i24 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i18 || l0.c0.f13058h != i20 || l0.c0.f13059i != i22 || l0.c0.f13060j != i24) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i18;
                l0.c0.f13058h = i20;
                l0.c0.f13059i = i22;
                l0.c0.f13060j = i24;
                u0.d.D2(l0.c0.K0(bArr[i17] & 255));
                u0.d.E2(l0.c0.K0(bArr[i19] & 255));
                u0.d.F2(l0.c0.K0(bArr[i21] & 255));
                u0.d.G2(l0.c0.K0(bArr[i23] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f5748f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 97) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 224, 2, iArr[0], iArr[1]);
    }
}
