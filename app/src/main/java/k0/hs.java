package k0;

import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class hs extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6238c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6239d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 13}, new int[]{12, 5}, new int[]{13, 6}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6240e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f6241f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f6242g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f6243h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(hs.this.f6242g);
            hs.this.f6240e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hs hsVar = hs.this;
            int i2 = hsVar.f6240e - 1;
            hsVar.f6240e = i2;
            if (i2 <= 0) {
                l0.b0.p0(hsVar.f6242g);
                hs.this.f6240e = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 1, 36);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 201, 3, (byte) time.hour, (byte) time.minute, DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f6241f, 1);
        st.A(this.f6243h);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f6238c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f6239d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f6238c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f6237b = i7;
                    break;
                }
                i7++;
            }
            int i9 = b4 & 255;
            if (i9 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 == 0) {
                    int i10 = this.f6237b;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f6237b = 255;
                }
                return;
            }
        }
        if (b2 == 65) {
            st.z0(99, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(100, bArr[i2 + 4] & 255);
            st.z0(101, bArr[i2 + 5] & 255);
            st.z0(102, bArr[i2 + 6] & 255);
            st.z0(103, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(104, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
            st.z0(105, bArr[i2 + 11] & 255);
            st.z0(106, bArr[i2 + 12] & 255);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i11 = i2 + 3;
            l0.c0.a((bArr[i11] >> 3) & 1, (bArr[i11] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i11] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 40) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b5 >> 6) & 1);
                st.z0(1, (b5 >> 7) & 1);
            } else {
                st.z0(2, (b5 >> 7) & 1);
                st.z0(1, (b5 >> 6) & 1);
            }
            st.z0(4, (b5 >> 5) & 1);
            st.z0(3, (b5 >> 4) & 1);
            st.z0(5, (b5 >> 3) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 3], bArr[i2 + 2], false, 5570);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i12 = i2 + 2;
                int i13 = bArr[i12] & 255;
                int i14 = i2 + 3;
                int i15 = bArr[i14] & 255;
                int i16 = i2 + 4;
                int i17 = bArr[i16] & 255;
                int i18 = i2 + 5;
                int i19 = bArr[i18] & 255;
                if (i13 == 0 && i15 == 0 && i17 == 0 && i19 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i13 || l0.c0.f13058h != i15 || l0.c0.f13059i != i17 || l0.c0.f13060j != i19) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i13;
                l0.c0.f13058h = i15;
                l0.c0.f13059i = i17;
                l0.c0.f13060j = i19;
                u0.d.D2(l0.c0.E0(bArr[i12] & 255));
                u0.d.E2(l0.c0.E0(bArr[i14] & 255));
                u0.d.F2(l0.c0.E0(bArr[i16] & 255));
                u0.d.G2(l0.c0.E0(bArr[i18] & 255));
                break;
            case 36:
                int i20 = bArr[i2 + 2] & 255;
                int i21 = bArr[i2 + 3] & 255;
                int i22 = bArr[i2 + 4] & 255;
                int i23 = bArr[i2 + 5] & 255;
                st.z0(10, (i20 >> 7) & 1);
                st.z0(11, (i20 >> 6) & 1);
                st.z0(12, (i20 >> 5) & 1);
                st.z0(13, (i20 >> 3) & 1);
                st.z0(63, (i20 >> 2) & 1);
                st.z0(65, (i20 >> 0) & 1);
                st.z0(16, (i20 >> 1) & 1);
                if (i21 != 1) {
                    if (i21 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i21 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i21 != 4) {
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
                st.z0(21, i22);
                int i24 = i23 & 255;
                if (i24 == 0) {
                    st.z0(27, -1);
                } else if (i24 < 38) {
                    st.z0(27, -2);
                } else if (i24 >= 38) {
                    st.z0(27, -3);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6241f);
        st.r0(this.f6243h);
        l0.b0.p0(this.f6242g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 107) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -57, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1 && iArr != null && iArr.length > 0) {
            z.k.s(227, -112, 1, iArr[0]);
        }
    }
}
