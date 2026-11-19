package k0;

import android.content.Intent;
import android.media.videoeditor.MediaArtistNativeHelper;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class w8 extends nt {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f11620k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11622c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11623d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 26}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 4}, new int[]{12, 3}, new int[]{18, 13}, new int[]{128, 25}, new int[]{129, 21}, new int[]{130, 3}, new int[]{131, 4}, new int[]{132, 6}, new int[]{133, 18}, new int[]{134, 1}, new int[]{135, 54}, new int[]{136, 5}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11624e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f11625f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11626g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11627h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o1.g0 f11628i = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f11629j = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(w8.this.f11626g);
            w8.this.f11624e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w8 w8Var = w8.this;
            int i2 = w8Var.f11624e - 1;
            w8Var.f11624e = i2;
            if (i2 <= 0) {
                l0.b0.p0(w8Var.f11626g);
                w8.this.f11624e = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                w8 w8Var2 = w8.this;
                w8Var2.d3(w8Var2.f11628i.b(1, 0));
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f11632a;

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f11632a = time;
            time.setToNow();
            Time time2 = this.f11632a;
            int i2 = time2.year;
            z.k.s(227, -126, 6, (byte) (i2 & 255), (byte) (((byte) ((i2 >> 8) & 15)) | (((byte) (time2.month + 1)) << 4)), (byte) time2.monthDay, (byte) time2.hour, (byte) time2.minute, (byte) time2.second);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f11628i.a();
        st.A(this.f11629j);
        u0.c.f17381m.a(this.f11625f, 1);
        int i2 = pt.f9195c;
        if (i2 == 6 || i2 == 7) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
            otVar.f8838o = 0;
            return;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8824a = new String[]{"com.syu.canbus"};
        otVar2.f8828e = 1;
        otVar2.f8829f = 1;
        otVar2.f8830g = 1;
        otVar2.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 17) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            st.z0(11, (b3 >> 6) & 1);
            st.z0(12, (b3 >> 4) & 1);
            st.z0(13, (b3 >> 3) & 1);
            st.z0(16, (b3 >> 1) & 1);
            int i7 = b4 & DhcpPacket.DHCP_DOMAIN_NAME;
            if (i7 == 1) {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            } else if (i7 == 2) {
                i5 = 0;
                i4 = 1;
                i6 = 1;
            } else if (i7 == 3) {
                i6 = 0;
                i5 = 0;
                i4 = 1;
            } else if (i7 == 4) {
                i6 = 0;
                i4 = 1;
                i5 = 1;
            } else if (i7 != 5) {
                i4 = 0;
                i6 = 0;
                i5 = 0;
            } else {
                i4 = 0;
                i6 = 0;
                i5 = 1;
            }
            st.z0(20, i4);
            st.z0(19, i6);
            st.z0(18, i5);
            st.z0(15, i5);
            st.z0(77, i7);
            st.z0(21, 15 & b5);
            int i8 = i2 + 5;
            byte b6 = bArr[i8];
            int i9 = i2 + 6;
            byte b7 = bArr[i9];
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b6 = bArr[i9];
                b7 = bArr[i8];
            }
            if (b6 == 0) {
                st.z0(27, -2);
            } else if (b6 == 30) {
                st.z0(27, -3);
            } else if (b6 <= 0 || b6 >= 30) {
                st.z0(27, -1);
            } else {
                st.z0(27, (b6 & 255) + 34);
            }
            if (b7 == 0) {
                st.z0(28, -2);
            } else if (b7 == 30) {
                st.z0(28, -3);
            } else if (b7 <= 0 || b7 >= 30) {
                st.z0(28, -1);
            } else {
                st.z0(28, (b7 & 255) + 34);
            }
            if (pt.a()) {
                int i10 = bArr[i2 + 7] & 255;
                if (i10 != 255 && i10 != 254 && i10 != 0) {
                    u0.d.A3((i10 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    return;
                }
                u0.d.A3(0);
            }
            return;
        }
        if (b2 == 40) {
            byte b8 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b8 >> 7) & 1);
                st.z0(2, (b8 >> 6) & 1);
            } else {
                st.z0(1, (b8 >> 6) & 1);
                st.z0(2, (b8 >> 7) & 1);
            }
            st.z0(3, (b8 >> 4) & 1);
            st.z0(4, (b8 >> 5) & 1);
            st.z0(5, (b8 >> 3) & 1);
            return;
        }
        if (b2 == 48) {
            st.l(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, false, MediaArtistNativeHelper.AudioSamplingFrequency.FREQ_12000);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 56) {
            int i11 = i2 + 2;
            if ((bArr[i11] & 255) != 255) {
                st.z0(102, bArr[i11] & 255);
            }
            int i12 = i2 + 3;
            if ((bArr[i12] & 255) != 255) {
                st.z0(103, bArr[i12] & 255);
            }
            int i13 = i2 + 4;
            if ((bArr[i13] & 255) != 255) {
                st.z0(104, bArr[i13] & 255);
            }
            int i14 = i2 + 5;
            if ((bArr[i14] & 255) != 255) {
                st.z0(105, bArr[i14] & 255);
            }
            int i15 = i2 + 6;
            if ((bArr[i15] & 255) != 255) {
                st.z0(98, bArr[i15] & 255);
            }
            int i16 = i2 + 7;
            if ((bArr[i16] & 255) != 255) {
                st.z0(99, bArr[i16] & 255);
            }
            int i17 = i2 + 8;
            if ((bArr[i17] & 255) != 255) {
                st.z0(100, bArr[i17] & 255);
            }
            int i18 = i2 + 9;
            if ((bArr[i18] & 255) != 255) {
                st.z0(101, bArr[i18] & 255);
                return;
            }
            return;
        }
        if (b2 == 57) {
            int i19 = i2 + 2;
            int i20 = bArr[i19] & 255;
            int i21 = i2 + 3;
            int i22 = bArr[i21] & 255;
            int i23 = i2 + 4;
            int i24 = bArr[i23] & 255;
            int i25 = i2 + 5;
            int i26 = bArr[i25] & 255;
            if (l0.c0.f13057g != i20 || l0.c0.f13058h != i22 || l0.c0.f13059i != i24 || l0.c0.f13060j != i26) {
                if ((i20 != 0 || i22 != 0 || i24 != 0 || i26 != 0) && f11620k == 0) {
                    c3();
                }
                l0.c0.f13057g = i20;
                l0.c0.f13058h = i22;
                l0.c0.f13059i = i24;
                l0.c0.f13060j = i26;
            }
            st.z0(106, bArr[i19] & 255);
            st.z0(107, bArr[i21] & 255);
            st.z0(108, bArr[i23] & 255);
            st.z0(109, bArr[i25] & 255);
            return;
        }
        if (b2 == 64) {
            if (pt.f9195c == 8) {
                st.z0(117, bArr[i2 + 2] & 255);
                st.z0(118, bArr[i2 + 3] & 255);
                st.z0(119, bArr[i2 + 4] & 255);
                st.z0(120, bArr[i2 + 5] & 255);
                st.z0(121, bArr[i2 + 6] & 255);
                st.z0(122, bArr[i2 + 7] & 255);
                return;
            }
            st.z0(110, bArr[i2 + 2] & 255);
            st.z0(111, bArr[i2 + 3] & 255);
            st.z0(112, bArr[i2 + 4] & 255);
            st.z0(113, bArr[i2 + 5] & 255);
            st.z0(114, bArr[i2 + 6] & 255);
            st.z0(115, bArr[i2 + 7] & 255);
            return;
        }
        if (b2 == 65) {
            st.z0(123, bArr[i2 + 2] & 255);
            st.z0(124, bArr[i2 + 3] & 255);
            st.z0(125, bArr[i2 + 4] & 255);
            st.z0(126, bArr[i2 + 5] & 255);
            st.z0(127, bArr[i2 + 6] & 255);
            st.z0(128, bArr[i2 + 7] & 255);
            return;
        }
        switch (b2) {
            case 33:
                if (pt.a()) {
                    byte b9 = bArr[i2 + 2];
                    byte b10 = bArr[i2 + 3];
                    this.f11622c = b9 & 255;
                    int i27 = 0;
                    while (true) {
                        iArr = this.f11623d;
                        if (i27 < iArr.length) {
                            int i28 = this.f11622c;
                            if (i28 != iArr[i27][0]) {
                                i27++;
                            } else if (i28 != 0) {
                                this.f11621b = i27;
                            }
                        }
                    }
                    int i29 = this.f11622c;
                    if (i29 == 9) {
                        if ((b10 & 255) == 1) {
                            if (h0.c.E == 4) {
                                l0.b0.l0(18, 0);
                                l0.b0.l0(18, 1);
                            } else if (!u0.i.l3().r3()) {
                                l0.b0.l0(13, 0);
                                l0.b0.l0(13, 1);
                            } else {
                                l0.b0.l0(18, 0);
                                l0.b0.l0(18, 1);
                            }
                        }
                    } else if (i29 != 10) {
                        int i30 = b10 & 255;
                        if (i30 != 1) {
                            if (i30 == 0) {
                                int i31 = this.f11621b;
                                if (i31 < iArr.length && i31 != 255) {
                                    l0.b0.l0(iArr[i31][1], 1);
                                }
                                this.f11621b = 255;
                            }
                        } else if (i27 < iArr.length) {
                            l0.b0.l0(iArr[i27][1], 0);
                        }
                    } else if ((b10 & 255) == 1) {
                        int i32 = pt.f9195c;
                        if (i32 == 4 || i32 == 5 || i32 == 8) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            int i33 = h0.c.E;
                            if (i33 == 3 || i33 == 4 || i33 == 5) {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                            } else if (!u0.i.l3().r3()) {
                                l0.b0.l0(12, 0);
                                l0.b0.l0(12, 1);
                            } else {
                                l0.b0.l0(26, 0);
                                l0.b0.l0(26, 1);
                            }
                        }
                    }
                }
                break;
            case 34:
                if (pt.a()) {
                    u0.d.R2(l0.e0.p(bArr[i2 + 2]));
                    u0.d.S2(l0.e0.p(bArr[i2 + 3]));
                    u0.d.T2(l0.e0.p(bArr[i2 + 4]));
                    u0.d.U2(l0.e0.p(bArr[i2 + 5]));
                }
                break;
            case 35:
                if (pt.a()) {
                    int i34 = i2 + 2;
                    int i35 = bArr[i34] & 255;
                    int i36 = i2 + 3;
                    int i37 = bArr[i36] & 255;
                    int i38 = i2 + 4;
                    int i39 = bArr[i38] & 255;
                    int i40 = i2 + 5;
                    int i41 = bArr[i40] & 255;
                    if (i35 == 0 && i37 == 0 && i39 == 0 && i41 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i35 || l0.c0.f13058h != i37 || l0.c0.f13059i != i39 || l0.c0.f13060j != i41) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i35;
                    l0.c0.f13058h = i37;
                    l0.c0.f13059i = i39;
                    l0.c0.f13060j = i41;
                    u0.d.D2(l0.e0.p(bArr[i34]));
                    u0.d.E2(l0.e0.p(bArr[i36]));
                    u0.d.F2(l0.e0.p(bArr[i38]));
                    u0.d.G2(l0.e0.p(bArr[i40]));
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f11628i.j();
        st.r0(this.f11629j);
        u0.c.f17381m.d(this.f11625f);
        l0.b0.p0(this.f11626g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 129) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 167, 2, iArr[0], iArr[1]);
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    d3(iArr[0]);
                    break;
                }
                break;
            case 7:
                z.k.s(227, 128, 2, iArr[0], iArr[1]);
                break;
        }
    }

    public final void c3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.ruifengs3.JhRuiFengS3TireAct")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.ruifengs3.JhRuiFengS3TireAct");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d3(int i2) {
        st.z0(116, i2);
        f11620k = i2;
        int iB = this.f11628i.b(1, 0);
        int i3 = f11620k;
        if (iB != i3) {
            this.f11628i.g(1, i3);
        }
    }
}
