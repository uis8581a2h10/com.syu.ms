package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class qs extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9691c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9692d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 13}, new int[]{6, 2}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 1}, new int[]{10, 12}, new int[]{11, 0}, new int[]{12, 7}, new int[]{13, 8}, new int[]{14, 31}, new int[]{15, 30}, new int[]{16, 34}, new int[]{17, 35}, new int[]{18, 32}, new int[]{19, 33}, new int[]{20, 29}, new int[]{21, 6}, new int[]{22, 9}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f9693e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9694f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f9695g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f9696h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 200, 6, 0, 0, 0, (byte) time.hour, (byte) time.minute, 0);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(qs.this.f9696h);
            qs.this.f9694f = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qs qsVar = qs.this;
            int i2 = qsVar.f9694f - 1;
            qsVar.f9694f = i2;
            if (i2 <= 0) {
                l0.b0.p0(qsVar.f9696h);
                qs.this.f9694f = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 53, 0);
                z.k.s(227, 144, 2, 48, 0);
            }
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
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        u0.c.f17381m.a(this.f9695g, 1);
        st.A(this.f9693e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 53) {
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i4 = i2 + 2;
                st.z0(1, (bArr[i4] >> 7) & 1);
                st.z0(2, (bArr[i4] >> 6) & 1);
            } else {
                int i5 = i2 + 2;
                st.z0(1, (bArr[i5] >> 6) & 1);
                st.z0(2, (bArr[i5] >> 7) & 1);
            }
            int i6 = i2 + 2;
            st.z0(3, (bArr[i6] >> 4) & 1);
            st.z0(4, (bArr[i6] >> 5) & 1);
            st.z0(5, (bArr[i6] >> 3) & 1);
            st.z0(0, (bArr[i6] >> 2) & 1);
            l0.c0.a((bArr[i6] >> 0) & 1, (bArr[i6] >> 1) & 1, 0);
            int i7 = bArr[i2 + 8] & 255;
            if (i7 == 0 || i7 == 255) {
                u0.d.B3(0);
            } else {
                u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((i7 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i7 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            }
            st.z0(98, ((bArr[i6] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(99, ((bArr[i2 + 9] << 8) & 65280) | ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            int i8 = i2 + 12;
            st.z0(100, (bArr[i8] >> 7) & 1);
            st.z0(101, (bArr[i8] >> 6) & 1);
            st.z0(102, ((bArr[i2 + 13] << 8) & 65280) | (bArr[i2 + 14] & 255));
            int i9 = i2 + 17;
            if ((bArr[i9] >> 7) == 1) {
                st.i(bArr[i9] & 127, 0, false, 50);
                return;
            } else {
                st.i(bArr[i9] & 127, 0, true, 50);
                return;
            }
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f9691c = b3 & 255;
                int i10 = 0;
                while (true) {
                    iArr = this.f9692d;
                    if (i10 < iArr.length) {
                        int i11 = this.f9691c;
                        if (i11 != iArr[i10][0]) {
                            i10++;
                        } else if (i11 != 0) {
                            this.f9690b = i10;
                        }
                    }
                }
                switch (this.f9691c) {
                    case 12:
                        for (int i12 = 0; i12 < (b4 & 255); i12++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                        break;
                    case 13:
                        for (int i13 = 0; i13 < (b4 & 255); i13++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                        break;
                    case 14:
                        for (int i14 = 0; i14 < (b4 & 255); i14++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                        break;
                    case 15:
                        for (int i15 = 0; i15 < (b4 & 255); i15++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                        break;
                    default:
                        int i16 = b4 & 255;
                        if (i16 == 1) {
                            if (i10 < iArr.length) {
                                l0.b0.l0(iArr[i10][1], 0);
                            }
                        } else if (i16 == 0) {
                            int i17 = this.f9690b;
                            if (i17 < iArr.length && i17 != 255) {
                                l0.b0.l0(iArr[i17][1], 1);
                            }
                            this.f9690b = 255;
                        }
                        break;
                }
                break;
            case 33:
                byte b5 = bArr[i2 + 2];
                int i18 = bArr[i2 + 3] & 255;
                st.z0(18, (i18 >> 7) & 1);
                st.z0(19, (i18 >> 6) & 1);
                st.z0(20, (i18 >> 5) & 1);
                st.z0(49, (i18 >> 4) & 1);
                st.z0(21, i18 & 15);
                int i19 = i2 + 4;
                int i20 = bArr[i19] & 255;
                int i21 = i2 + 5;
                int i22 = bArr[i21] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i20 = bArr[i21] & 255;
                    i22 = bArr[i19] & 255;
                }
                if (i20 == 0) {
                    st.z0(27, -2);
                } else if (i20 == 255) {
                    st.z0(27, -3);
                } else if (i20 == 127) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, i20 * 5);
                }
                if (i22 == 0) {
                    st.z0(28, -2);
                } else if (i22 == 255) {
                    st.z0(28, -3);
                } else if (i22 == 127) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, i22 * 5);
                }
                break;
            case 34:
                u0.d.R2(l0.c0.V0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.V0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.V0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.V0(bArr[i2 + 5] & 255));
                int i23 = i2 + 6;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 7;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 8;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 9;
                int i30 = bArr[i29] & 255;
                if (u0.b.f17342o == 0) {
                    if (l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) {
                        if (i24 != 0 || i26 != 0 || i28 != 0 || i30 != 0) {
                            u0.d.C2(1);
                        } else if (u0.b.f17345p == 1) {
                            l0.c0.f13061k = 2;
                            l0.b0.b(l0.c0.f13062l);
                        }
                    }
                    l0.c0.f13057g = i24;
                    l0.c0.f13058h = i26;
                    l0.c0.f13059i = i28;
                    l0.c0.f13060j = i30;
                }
                u0.d.D2(l0.c0.V0(bArr[i23] & 255));
                u0.d.E2(l0.c0.V0(bArr[i25] & 255));
                u0.d.F2(l0.c0.V0(bArr[i27] & 255));
                u0.d.G2(l0.c0.V0(bArr[i29] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f9695g);
        l0.b0.p0(this.f9696h);
        st.r0(this.f9693e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 103) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 0) {
            return;
        }
        z.k.s(227, -112, 2, iArr[0], iArr[1]);
    }
}
