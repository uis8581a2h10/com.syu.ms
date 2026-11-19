package k0;

import android.drm.DrmManagerClient;
import android.opengl.GLES10;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class ff extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5237c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5238d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f5239e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f5240f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f5241g = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ff.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ff.this.c3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 198, 7, 80, (byte) time.hour, (byte) time.minute, (byte) time.second, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay);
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
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f5241g);
        st.A(this.f5239e);
        y0.g.f18089d.a(this.f5240f, 1);
        y0.g.f18090e.a(this.f5240f, 1);
        w0.e.f17810a.a(this.f5239e, 1);
        w0.e.f17814e.a(this.f5239e, 1);
        u0.c.f17388t.d(this.f5239e);
        u0.c.f17387s.d(this.f5239e);
        u0.c.f17369a.d(this.f5239e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7 = bArr[i2] & 255;
        if (i7 == 36) {
            byte b2 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b2 >> 6) & 1);
                st.z0(1, (b2 >> 7) & 1);
            } else {
                st.z0(2, (b2 >> 7) & 1);
                st.z0(1, (b2 >> 6) & 1);
            }
            st.z0(4, (b2 >> 5) & 1);
            st.z0(3, (b2 >> 4) & 1);
            st.z0(0, (b2 >> 2) & 1);
            st.z0(5, (b2 >> 3) & 1);
        }
        if (i7 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, GLES10.GL_AMBIENT);
            return;
        }
        if (i7 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (i7 == 50) {
            int i8 = i2 + 2;
            st.z0(99, (bArr[i8] >> 7) & 1);
            st.z0(100, (bArr[i8] >> 6) & 1);
            st.z0(101, (bArr[i8] >> 0) & 15);
            st.z0(102, (bArr[i2 + 3] >> 4) & 15);
            int i9 = i2 + 4;
            st.z0(103, (bArr[i9] >> 6) & 3);
            st.z0(104, (bArr[i9] >> 5) & 1);
            st.z0(105, (bArr[i9] >> 4) & 1);
            st.z0(106, (bArr[i9] >> 2) & 3);
            st.z0(107, (bArr[i9] >> 1) & 1);
            st.z0(108, bArr[i2 + 5] & 255);
            st.z0(109, bArr[i2 + 6] & 255);
            return;
        }
        if (i7 == 65) {
            byte b3 = bArr[i2 + 2];
            int i10 = b3 & 127;
            u0.d.A3((b3 & 128) != 0 ? 1000 - (i10 * 10) : (i10 * 10) + 1000);
            st.z0(118, bArr[i2 + 3] & 255);
            st.z0(119, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(120, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(121, (bArr[i2 + 10] & 255) | ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | (65280 & (bArr[i2 + 9] << 8)));
            return;
        }
        if (i7 == 210) {
            st.z0(110, bArr[i2 + 2] & 255);
            st.z0(111, bArr[i2 + 3] & 255);
            st.z0(112, bArr[i2 + 4] & 255);
            st.z0(113, 255 & bArr[i2 + 5]);
            int i11 = i2 + 6;
            st.z0(114, (bArr[i11] >> 6) & 3);
            st.z0(115, (bArr[i11] >> 4) & 3);
            st.z0(116, (bArr[i11] >> 2) & 3);
            st.z0(117, (bArr[i11] >> 0) & 3);
            return;
        }
        switch (i7) {
            case 32:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f5237c = b4 & 255;
                int i12 = 0;
                while (true) {
                    iArr = this.f5238d;
                    if (i12 < iArr.length) {
                        int i13 = this.f5237c;
                        if (i13 != iArr[i12][0]) {
                            i12++;
                        } else if (i13 != 0) {
                            this.f5236b = i12;
                        }
                    }
                }
                int i14 = this.f5237c;
                if (i14 == 3) {
                    if ((b5 & 255) == 1) {
                        int i15 = h0.c.E;
                        if (i15 == 4 || i15 == 5 || i15 == 3) {
                            h0.c.f2486b.e();
                        } else {
                            l0.b0.l0(3, 0);
                            l0.b0.l0(3, 1);
                        }
                    }
                } else if (i14 != 4) {
                    int i16 = b5 & 255;
                    if (i16 != 1) {
                        if (i16 == 0) {
                            int i17 = this.f5236b;
                            if (i17 < iArr.length && i17 != 255) {
                                l0.b0.l0(iArr[i17][1], 1);
                            }
                            this.f5236b = 255;
                        }
                    } else if (i12 < iArr.length) {
                        l0.b0.l0(iArr[i12][1], 0);
                    }
                } else if ((b5 & 255) == 1) {
                    if (h0.c.E != 4) {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                    } else {
                        h0.c.f2486b.n();
                    }
                }
                break;
            case 33:
                byte b6 = bArr[i2 + 2];
                byte b7 = bArr[i2 + 3];
                byte b8 = bArr[i2 + 4];
                int i18 = i2 + 5;
                byte b9 = bArr[i18];
                int i19 = i2 + 6;
                byte b10 = bArr[i19];
                st.z0(11, (b6 >> 6) & 1);
                st.z0(12, (b6 >> 5) & 1);
                st.z0(13, (b6 >> 3) & 1);
                st.z0(14, (b6 >> 2) & 1);
                st.z0(16, (b6 >> 1) & 1);
                st.z0(15, (b6 >> 0) & 1);
                int i20 = b7 & 255;
                if (i20 != 1) {
                    if (i20 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i20 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i20 == 4) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (i20 != 5) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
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
                st.z0(21, b8 & 255);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b9 = bArr[i19];
                    b10 = bArr[i18];
                }
                byte b11 = b10;
                int i21 = b9 & 255;
                if (i21 == 0) {
                    st.z0(27, -2);
                } else if (i21 == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i21);
                }
                int i22 = b11 & 255;
                if (i22 == 0) {
                    st.z0(28, -2);
                } else if (i22 == 255) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i22);
                }
                int i23 = i2 + 7;
                st.z0(29, (bArr[i23] >> 4) & 15);
                st.z0(30, (bArr[i23] >> 0) & 15);
                break;
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f5239e);
        st.r0(this.f5241g);
        y0.g.f18089d.d(this.f5240f);
        y0.g.f18090e.d(this.f5240f);
        w0.e.f17810a.d(this.f5239e);
        w0.e.f17814e.d(this.f5239e);
        u0.c.f17388t.d(this.f5239e);
        u0.c.f17387s.d(this.f5239e);
        u0.c.f17369a.d(this.f5239e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 122) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, 198, 2, iArr[0], iArr[1]);
    }

    public void a3() {
        b3();
        int i2 = u0.b.D;
        int i3 = 0;
        if (i2 == 1) {
            int[] iArr = new int[6];
            iArr[0] = 194;
            iArr[1] = 4;
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[2] = 1;
            } else if (i6 == 65537) {
                iArr[2] = 2;
            } else if (i6 == 65538) {
                iArr[2] = 3;
            } else if (i6 == 0) {
                iArr[2] = 17;
            } else if (i6 == 1) {
                iArr[2] = 18;
            }
            iArr[3] = i4 & 255;
            iArr[4] = (i4 >> 8) & 255;
            iArr[5] = (i5 % 6) + 1;
            int[] iArr2 = new int[7];
            iArr2[0] = 227;
            while (i3 < 6) {
                int i7 = i3 + 1;
                iArr2[i7] = iArr[i3];
                i3 = i7;
            }
            z.k.s(iArr2);
            return;
        }
        if (i2 == 4) {
            int[] iArr3 = new int[8];
            iArr3[0] = 195;
            iArr3[1] = 6;
            if (n0.k4.f16508b == 8) {
                iArr3[3] = o0.e.C;
                iArr3[2] = o0.e.B;
            } else {
                iArr3[2] = o0.e.C;
                iArr3[3] = o0.e.B;
            }
            iArr3[4] = 0;
            iArr3[5] = 0;
            int i8 = o0.e.f16789r;
            iArr3[6] = i8 / 60;
            iArr3[7] = i8 % 60;
            int[] iArr4 = new int[9];
            iArr4[0] = 227;
            while (i3 < 8) {
                int i9 = i3 + 1;
                iArr4[i9] = iArr3[i3];
                i3 = i9;
            }
            z.k.s(iArr4);
            return;
        }
        if (i2 != 6) {
            if (i2 != 8 && i2 != 9) {
                int[] iArr5 = {195, 6, 0, 0, 0, 0, 0, 0};
                int[] iArr6 = new int[9];
                iArr6[0] = 227;
                while (i3 < 8) {
                    int i10 = i3 + 1;
                    iArr6[i10] = iArr5[i3];
                    i3 = i10;
                }
                z.k.s(iArr6);
                return;
            }
            int i11 = u0.b.v3;
            int i12 = u0.b.u3;
            int i13 = u0.b.w3;
            int[] iArr7 = {195, 6, i11 & 255, (i11 >> 8) & 255, i12 & 255, (i12 >> 8) & 255, i13 / 60, i13 % 60};
            int[] iArr8 = new int[9];
            iArr8[0] = 227;
            while (i3 < 8) {
                int i14 = i3 + 1;
                iArr8[i14] = iArr7[i3];
                i3 = i14;
            }
            z.k.s(iArr8);
        }
    }

    public void b3() {
        int i2;
        int i3 = 8;
        int i4 = 48;
        switch (u0.b.D) {
            case 0:
                i3 = 0;
                break;
            case 1:
                i3 = 1;
                i4 = 1;
                break;
            case 2:
                i4 = 64;
                i3 = 5;
                break;
            case 3:
                i3 = 11;
                break;
            case 4:
                int i5 = o0.e.H;
                if (i5 == 1) {
                    i2 = 2;
                } else if (i5 == 2) {
                    i2 = 9;
                } else {
                    i2 = i5 == 3 ? 8 : 0;
                }
                i4 = n0.k4.f16508b == 8 ? 33 : 16;
                i3 = i2;
                break;
            case 5:
                i3 = 7;
                break;
            case 6:
                i3 = 3;
                break;
            case 7:
                i3 = 6;
                i4 = 18;
                break;
            case 8:
            case 10:
                i4 = 19;
                break;
            case 9:
            default:
                i3 = 12;
                break;
        }
        z.k.s(227, 192, 2, i3, i4);
    }

    public void c3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = iArr[2] | 128;
        }
        if (y0.f.C0 > 30) {
            iArr[2] = 30;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }
}
