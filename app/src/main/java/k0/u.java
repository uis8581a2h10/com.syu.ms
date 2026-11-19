package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.videoeditor.MediaProperties;
import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.Bundle;
import android.os.SystemProperties;
import android.text.Spanned;
import android.util.Log;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class u extends nt {
    public static int E;
    public static int[] F = {0, 0, 7, 3, 8, 2, 6, 4, 9, 1, 9, 9, 9, 9, 9, 9, 9};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10805f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f10808i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10801b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10802c = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10806g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f10807h = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 3}, new int[]{6, 4}, new int[]{7, -1}, new int[]{8, 33}, new int[]{9, 32}, new int[]{10, 18}, new int[]{11, 26}, new int[]{12, 2}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 29}, new int[]{23, 54}, new int[]{40, 13}, new int[]{48, 1}, new int[]{49, 5}, new int[]{129, 0}, new int[]{130, 3}, new int[]{131, 4}, new int[]{133, 38}, new int[]{138, 40}, new int[]{139, 41}, new int[]{140, 42}, new int[]{141, 43}, new int[]{142, 44}, new int[]{143, 45}, new int[]{144, 36}, new int[]{145, 11}, new int[]{151, 34}, new int[]{152, 35}, new int[]{153, 32}, new int[]{154, 33}, new int[]{168, 18}, new int[]{170, 29}, new int[]{172, 2}, new int[]{173, 24}, new int[]{176, 46}, new int[]{177, 47}, new int[]{178, 48}, new int[]{179, 49}, new int[]{180, 50}, new int[]{181, 51}, new int[]{182, 3}, new int[]{183, 4}, new int[]{184, 32}, new int[]{185, 33}, new int[]{186, 22}, new int[]{188, 27}, new int[]{189, 28}, new int[]{191, 5}, new int[]{192, 25}, new int[]{193, 56}, new int[]{195, 12}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10809j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f10810k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f10811l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f10812m = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10813n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f10814o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f10815p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f10816q = new e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f10817r = new f();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f10818s = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10819t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10820u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10821v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10822w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f10823x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f10824y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f10825z = 0;
    public int A = 0;
    public int B = 255;
    public final Runnable C = new g();
    public int D = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(u.this.f10811l);
            u uVar = u.this;
            uVar.f10809j = 5;
            uVar.f10801b = 0;
            uVar.f10802c = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVar = u.this;
            int i2 = uVar.f10809j - 1;
            uVar.f10809j = i2;
            if (i2 <= 0) {
                l0.b0.p0(uVar.f10811l);
                u.this.f10809j = 5;
                return;
            }
            if (u0.b.f17301a0 == 1) {
                int i3 = pt.f9195c;
                if (i3 == 0 || i3 == 1 || i3 == 2 || i3 == 3 || i3 == 6 || i3 == 7 || i3 == 8 || i3 == 9) {
                    z.k.s(227, 2, 36, 19, 3);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            boolean z3 = true;
            if (u.this.f10812m.equals(h0.c.f2498h)) {
                z2 = false;
            } else {
                u.this.f10812m = h0.c.f2498h;
                if (u.this.f10812m == null) {
                    u.this.f10812m = ProxyProperties.LOCAL_EXCL_LIST;
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            if (h0.c.E != u.this.f10813n) {
                u.this.f10813n = h0.c.E;
            } else {
                z3 = z2;
            }
            if (z3) {
                u uVar = u.this;
                uVar.p3(uVar.f10812m);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.n3((byte) -110, u0.b.l3);
            if (u0.b.D == 9) {
                u.this.n3((byte) -110, ProxyProperties.LOCAL_EXCL_LIST);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.n3((byte) -109, u0.b.n3);
            if (u0.b.D == 9) {
                u.this.n3((byte) -109, ProxyProperties.LOCAL_EXCL_LIST);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.n3((byte) -108, u0.b.m3);
            if (u0.b.D == 9) {
                u.this.n3((byte) -108, ProxyProperties.LOCAL_EXCL_LIST);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVar = u.this;
            uVar.A = 0;
            uVar.f10825z = 0;
            uVar.d3();
        }
    }

    public class h extends BroadcastReceiver {
        public h() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z2;
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (!"AUTONAVI_STANDARD_BROADCAST_SEND".equals(action) || extras == null) {
                return;
            }
            try {
                if (!u.this.f10818s.equals(extras.getString("CUR_ROAD_NAME")) && extras.getString("CUR_ROAD_NAME") != null) {
                    Log.d("LG", "CUR_ROAD_NAME = " + u.this.f10818s);
                    u.this.f10818s = extras.getString("CUR_ROAD_NAME");
                    u uVar = u.this;
                    uVar.c3(229, uVar.f10818s);
                }
                if (u.this.f10820u != extras.getInt("SEG_REMAIN_DIS")) {
                    u.this.f10820u = extras.getInt("SEG_REMAIN_DIS");
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (u.this.f10819t != extras.getInt("ROUTE_REMAIN_DIS")) {
                    u.this.f10819t = extras.getInt("ROUTE_REMAIN_DIS");
                    u uVar2 = u.this;
                    if (uVar2.f10819t == 0) {
                        uVar2.A = 0;
                        uVar2.f10825z = 0;
                    } else {
                        uVar2.A = 1;
                        uVar2.f10825z = 1;
                    }
                    uVar2.f10823x = ((extras.getInt("ROUTE_ALL_DIS") - extras.getInt("ROUTE_REMAIN_DIS")) * 100) / extras.getInt("ROUTE_ALL_DIS");
                    z2 = true;
                }
                if (u.this.f10821v != extras.getInt("CAR_DIRECTION")) {
                    u.this.f10821v = extras.getInt("CAR_DIRECTION");
                    z2 = true;
                }
                if (u.this.f10822w != extras.getInt("ROUTE_ALL_TIME")) {
                    u.this.f10822w = extras.getInt("ROUTE_ALL_TIME");
                    z2 = true;
                }
                if (u.this.f10824y != extras.getInt("ICON")) {
                    u.this.f10824y = extras.getInt("ICON");
                    z2 = true;
                }
                if (z2) {
                    u.this.d3();
                    o1.j.e(o1.l.a(), u.this.C);
                    o1.j.b(o1.l.a(), u.this.C, 20000L);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ h(u uVar, a aVar) {
            this();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x014b  */
    /* JADX WARN: Code duplicated, block: B:97:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0150  */
    @Override // k0.nt
    public void O2(int[] iArr) {
        int i2;
        int i3;
        if (iArr == null || iArr.length < 2) {
            return;
        }
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    a3(1, 0);
                } else {
                    a3(1, 1);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    a3(2, 0);
                } else {
                    a3(2, 1);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    a3(4, 0);
                } else {
                    a3(4, 1);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    a3(5, 0);
                } else {
                    a3(5, 1);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    a3(6, 0);
                } else {
                    a3(6, 1);
                }
                break;
            case 38:
                if (iArr[1] == 1) {
                    a3(7, 0);
                } else if (iArr[1] == 0) {
                    a3(7, 1);
                }
                break;
            case 39:
                int i4 = pt.f9195c;
                if (i4 < 3 || i4 == 9) {
                    if (iArr[1] == -2) {
                        E--;
                    } else if (iArr[1] != -1) {
                        if (iArr[1] >= 0) {
                            i2 = 7;
                            if (iArr[1] <= 7) {
                                E = iArr[1];
                            }
                        }
                        i3 = E;
                        if (i3 < 0) {
                            E = 0;
                        } else if (i3 > i2) {
                            E = i2;
                        }
                        a3(11, E);
                    } else {
                        E++;
                    }
                    i2 = 7;
                    i3 = E;
                    if (i3 < 0) {
                        E = 0;
                    } else if (i3 > i2) {
                        E = i2;
                    }
                    a3(11, E);
                    break;
                } else if (iArr[1] != -1) {
                    a3(12, 0);
                } else {
                    a3(11, 0);
                }
                break;
            case 41:
                int i5 = pt.f9203g[27];
                this.D = i5;
                int i6 = pt.f9195c;
                if (i6 < 3 || i6 == 9) {
                    if (iArr[1] == 0) {
                        if (i5 == -2) {
                            this.D = 30;
                        } else if (i5 == -3) {
                            this.D = 59;
                        } else {
                            this.D = i5 - 1;
                        }
                    } else if (i5 == -2) {
                        this.D = 31;
                    } else if (i5 == -3) {
                        this.D = 60;
                    } else {
                        this.D = i5 + 1;
                    }
                    if (i6 != 0) {
                        int i7 = this.D;
                        if (i7 <= 30) {
                            a3(12, 254);
                        } else if (i7 < 60) {
                            a3(12, i7);
                        } else {
                            a3(12, 255);
                        }
                    } else {
                        int i8 = this.D;
                        if (i8 <= 30) {
                            a3(12, 255);
                        } else if (i8 < 60) {
                            a3(12, 90 - i8);
                        } else {
                            a3(12, 254);
                        }
                    }
                } else if (iArr[1] == 0) {
                    a3(14, 0);
                } else {
                    a3(13, 0);
                }
                break;
            case 42:
                int i9 = pt.f9203g[28];
                this.D = i9;
                int i10 = pt.f9195c;
                if (i10 < 3 || i10 == 9) {
                    if (iArr[1] == 0) {
                        if (i9 == -2) {
                            this.D = 30;
                        } else if (i9 == -3) {
                            this.D = 59;
                        } else {
                            this.D = i9 - 1;
                        }
                    } else if (i9 == -2) {
                        this.D = 31;
                    } else if (i9 == -3) {
                        this.D = 60;
                    } else {
                        this.D = i9 + 1;
                    }
                    if (i10 != 0) {
                        int i11 = this.D;
                        if (i11 <= 30) {
                            a3(13, 254);
                        } else if (i11 < 60) {
                            a3(13, i11);
                        } else {
                            a3(13, 255);
                        }
                    } else {
                        int i12 = this.D;
                        if (i12 <= 30) {
                            a3(13, 255);
                        } else if (i12 < 60) {
                            a3(13, 90 - i12);
                        } else {
                            a3(13, 254);
                        }
                    }
                } else if (iArr[1] == 0) {
                    a3(16, 0);
                } else {
                    a3(15, 0);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        otVar.f8832i = 1;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        int i2 = pt.f9195c;
        if (i2 == 3 || i2 == 4 || i2 == 5) {
            this.f8513a.f8840q = 1;
        } else {
            this.f8513a.f8840q = 0;
        }
        if (pt.a()) {
            st.A(l0.h0.f13103e);
            w0.e.f17810a.a(l0.h0.f13103e, 1);
            w0.e.f17814e.a(l0.h0.f13103e, 1);
        }
        u0.c.f17381m.a(this.f10810k, 1);
        int i3 = pt.f9195c;
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            h0.d.f2523a.a(this.f10814o, 1);
            h0.d.f2525c.a(this.f10814o, 1);
            u0.c.f17383o.a(this.f10815p, 1);
            u0.c.f17385q.a(this.f10816q, 1);
            u0.c.f17384p.a(this.f10817r, 1);
            this.f10808i = new h(this, null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
            App.c().registerReceiver(this.f10808i, intentFilter);
            d3();
        }
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01df  */
    /* JADX WARN: Code duplicated, block: B:70:0x022b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x022f  */
    /* JADX WARN: Code duplicated, block: B:73:0x023a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0242  */
    /* JADX WARN: Code duplicated, block: B:76:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x024d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0259  */
    /* JADX WARN: Code duplicated, block: B:79:0x0261  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b2;
        int i9;
        byte b3;
        int i10;
        byte b4 = bArr[i2 + 1];
        if (b4 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b4 == 41) {
            if (pt.f9195c == 9) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 19918);
                return;
            }
            return;
        }
        if (b4 == 52) {
            st.z0(105, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(106, (bArr[i2 + 8] & 255) | ((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280));
            return;
        }
        if (b4 == 63) {
            int i11 = i2 + 2;
            st.z0(103, (bArr[i11] >> 5) & 1);
            st.z0(104, (bArr[i11] >> 4) & 1);
            return;
        }
        if (b4 == 65) {
            if (pt.a() || pt.f9195c == 6) {
                u0.d.R2(l0.h0.o(bArr[i2 + 2] & 255));
                u0.d.S2(l0.h0.o(bArr[i2 + 3] & 255));
                u0.d.T2(l0.h0.o(bArr[i2 + 4] & 255));
                u0.d.U2(l0.h0.o(bArr[i2 + 5] & 255));
                int i12 = i2 + 6;
                int i13 = bArr[i12] & 255;
                int i14 = i2 + 7;
                int i15 = bArr[i14] & 255;
                int i16 = i2 + 8;
                int i17 = bArr[i16] & 255;
                int i18 = i2 + 9;
                int i19 = bArr[i18] & 255;
                if (i13 > 7 && i15 > 7 && i17 > 7 && i19 > 7) {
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
                u0.d.D2(l0.h0.o(bArr[i12] & 255));
                u0.d.E2(l0.h0.o(bArr[i14] & 255));
                u0.d.F2(l0.h0.o(bArr[i16] & 255));
                u0.d.G2(l0.h0.o(bArr[i18] & 255));
                return;
            }
            return;
        }
        if (b4 == 72) {
            st.z0(107, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(108, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(109, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(110, (bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280));
            return;
        }
        if (b4 == 97) {
            st.z0(111, bArr[i2 + 4] & 255);
            int i20 = i2 + 3;
            st.z0(112, (bArr[i20] >> 4) & 15);
            st.z0(113, (bArr[i20] >> 0) & 15);
            int i21 = i2 + 6;
            st.z0(114, (bArr[i21] >> 4) & 15);
            st.z0(115, (bArr[i21] >> 0) & 15);
            int i22 = i2 + 7;
            st.z0(116, (bArr[i22] >> 4) & 15);
            st.z0(117, (bArr[i22] >> 0) & 15);
            int i23 = i2 + 8;
            st.z0(118, (bArr[i23] >> 4) & 15);
            st.z0(119, (bArr[i23] >> 2) & 3);
            st.z0(120, (bArr[i23] >> 0) & 3);
            int i24 = i2 + 9;
            st.z0(121, (bArr[i24] >> 4) & 15);
            st.z0(122, (bArr[i24] >> 0) & 15);
            int i25 = i2 + 10;
            st.z0(123, (bArr[i25] >> 4) & 15);
            st.z0(124, (bArr[i25] >> 2) & 3);
            st.z0(125, (bArr[i25] >> 0) & 3);
            return;
        }
        if (b4 == 104) {
            int i26 = i2 + 3;
            st.z0(100, (bArr[i26] >> 7) & 1);
            st.z0(101, (bArr[i26] >> 4) & 1);
            st.z0(37, (bArr[i26] >> 4) & 1);
            st.z0(102, (bArr[i26] >> 3) & 1);
            return;
        }
        if (b4 == 17) {
            if (pt.a() || pt.f9195c == 6) {
                if ((bArr[i2 + 2] & 2) != 0) {
                    st.b(1);
                } else {
                    st.b(0);
                }
                byte b5 = bArr[i2 + 4];
                byte b6 = bArr[i2 + 5];
                this.f10804e = b5 & 255;
                int i27 = 0;
                while (true) {
                    iArr = this.f10807h;
                    if (i27 >= iArr.length) {
                        break;
                    }
                    int i28 = this.f10804e;
                    if (i28 == iArr[i27][0]) {
                        if (i28 == 0) {
                            break;
                        }
                        this.f10803d = i27;
                        break;
                    }
                    i27++;
                }
                int i29 = b6 & 255;
                if (i29 == 1) {
                    if (i27 < iArr.length) {
                        l0.b0.l0(iArr[i27][1], 0);
                    }
                } else if (i29 == 0) {
                    int i30 = this.f10803d;
                    if (i30 < iArr.length && i30 != 255) {
                        l0.b0.l0(iArr[i30][1], 1);
                    }
                    this.f10803d = 255;
                }
            }
            if (pt.f9195c != 9) {
                st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
                return;
            }
            return;
        }
        if (b4 == 18) {
            byte b7 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b7 >> 6) & 1);
                st.z0(2, (b7 >> 7) & 1);
            } else {
                st.z0(1, (b7 >> 7) & 1);
                st.z0(2, (b7 >> 6) & 1);
            }
            st.z0(3, (b7 >> 5) & 1);
            st.z0(4, (b7 >> 4) & 1);
            st.z0(5, (b7 >> 3) & 1);
            return;
        }
        if (b4 == 33) {
            if (pt.a()) {
                byte b8 = bArr[i2 + 3];
                this.f10805f = (bArr[i2 + 2] & 255) | 128;
                int i31 = 0;
                while (true) {
                    iArr2 = this.f10807h;
                    if (i31 >= iArr2.length) {
                        break;
                    }
                    int i32 = this.f10805f;
                    if (i32 == iArr2[i31][0]) {
                        if (i32 == 0) {
                            break;
                        }
                        this.f10806g = i31;
                        break;
                    }
                    i31++;
                }
                if ((b8 & 255) != 0) {
                    if (i31 < iArr2.length) {
                        l0.b0.l0(iArr2[i31][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i33 = this.f10806g;
                    if (i33 < iArr2.length && i33 != 255) {
                        l0.b0.l0(iArr2[i33][1], 1);
                    }
                    this.f10806g = 255;
                    return;
                }
            }
            return;
        }
        if (b4 == 34) {
            if (pt.a()) {
                byte b9 = bArr[i2 + 2];
                byte b10 = bArr[i2 + 3];
                if (b9 != 1) {
                    if (b9 == 2 && b10 != (i4 = this.f10802c)) {
                        if (b10 > i4) {
                            for (int i34 = 0; i34 < b10 - this.f10802c; i34++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        } else if (b10 < i4) {
                            for (int i35 = 0; i35 < this.f10802c - b10; i35++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        }
                        this.f10802c = b10;
                        return;
                    }
                    return;
                }
                int i36 = this.f10801b;
                if (b10 != i36) {
                    if (b10 > i36) {
                        for (int i37 = 0; i37 < b10 - this.f10801b; i37++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                    } else if (b10 < i36) {
                        for (int i38 = 0; i38 < this.f10801b - b10; i38++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                    }
                    this.f10801b = b10;
                    return;
                }
                return;
            }
            return;
        }
        if (b4 != 49) {
            if (b4 != 50) {
                return;
            }
            int i39 = i2 + 4;
            int i40 = i2 + 5;
            st.z0(99, ((bArr[i39] << 8) & 65280) | (bArr[i40] & 255));
            st.z0(1032, ((bArr[i39] << 8) & 65280) | (bArr[i40] & 255));
            st.z0(98, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
            return;
        }
        byte b11 = bArr[i2 + 2];
        st.z0(10, (b11 >> 6) & 1);
        st.z0(14, (b11 >> 2) & 1);
        int i41 = b11 & 3;
        if (i41 == 0) {
            st.z0(11, 0);
            st.z0(53, 0);
        } else if (i41 == 1) {
            st.z0(11, 1);
            st.z0(53, 0);
        } else if (i41 == 3) {
            st.z0(11, 1);
            st.z0(53, 1);
        }
        byte b12 = bArr[i2 + 3];
        st.z0(17, (b12 >> 7) & 1);
        st.z0(65, (b12 >> 6) & 1);
        st.z0(66, (b12 >> 5) & 1);
        st.z0(12, (b12 >> 4) & 1);
        st.z0(13, (b12 >> 3) & 1);
        byte b13 = bArr[i2 + 4];
        st.z0(69, (b13 >> 6) & 3);
        st.z0(16, (b13 >> 5) & 1);
        st.z0(30, (b13 >> 2) & 3);
        st.z0(29, (b13 >> 0) & 3);
        int i42 = i2 + 5;
        st.z0(32, (bArr[i42] >> 2) & 3);
        st.z0(31, (bArr[i42] >> 0) & 3);
        byte b14 = bArr[i2 + 6];
        st.z0(77, b14 & 255);
        if (b14 != 10) {
            switch (b14) {
                case 2:
                    i5 = 1;
                    i7 = 0;
                    i6 = i7;
                    break;
                case 3:
                    i6 = 1;
                    i5 = 0;
                    i7 = 0;
                    break;
                case 4:
                    i5 = 1;
                    i6 = 1;
                    i7 = 0;
                    break;
                case 5:
                    i7 = 1;
                    i6 = 1;
                    i5 = 0;
                    break;
                case 6:
                    i7 = 1;
                    i5 = 0;
                    i6 = 0;
                    break;
                case 7:
                    i5 = 1;
                    i7 = 1;
                    i6 = 0;
                    break;
                default:
                    i5 = 0;
                    break;
            }
            st.z0(18, i5);
            st.z0(19, i7);
            st.z0(20, i6);
            byte b15 = bArr[i2 + 7];
            st.z0(21, b15);
            E = b15 & 255;
            i8 = i2 + 8;
            b2 = bArr[i8];
            i9 = i2 + 9;
            b3 = bArr[i9];
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b2 = bArr[i9];
                b3 = bArr[i8];
            }
            i10 = pt.f9195c;
            if (i10 != 0 || i10 == 3) {
                if (b2 == -2) {
                    st.z0(27, -3);
                } else if (b2 != -1) {
                    st.z0(27, 90 - (b2 & 255));
                } else {
                    st.z0(27, -2);
                }
                if (b3 == -2) {
                    st.z0(28, -3);
                } else if (b3 != -1) {
                    st.z0(28, 90 - (b3 & 255));
                } else {
                    st.z0(28, -2);
                }
            } else {
                if (b2 == -2) {
                    st.z0(27, -2);
                } else if (b2 != -1) {
                    st.z0(27, b2 & 255);
                } else {
                    st.z0(27, -3);
                }
                if (b3 == -2) {
                    st.z0(28, -2);
                } else if (b3 != -1) {
                    st.z0(28, b3 & 255);
                } else {
                    st.z0(28, -3);
                }
            }
            if (!pt.a() || pt.f9195c == 6) {
                l0.h0.u(bArr[i2 + 13] & 255);
            }
            return;
        }
        i5 = 1;
        i7 = i5;
        i6 = i7;
        st.z0(18, i5);
        st.z0(19, i7);
        st.z0(20, i6);
        byte b16 = bArr[i2 + 7];
        st.z0(21, b16);
        E = b16 & 255;
        i8 = i2 + 8;
        b2 = bArr[i8];
        i9 = i2 + 9;
        b3 = bArr[i9];
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b2 = bArr[i9];
            b3 = bArr[i8];
        }
        i10 = pt.f9195c;
        if (i10 != 0) {
            if (b2 == -2) {
                st.z0(27, -3);
            } else if (b2 != -1) {
                st.z0(27, 90 - (b2 & 255));
            } else {
                st.z0(27, -2);
            }
            if (b3 == -2) {
                st.z0(28, -3);
            } else if (b3 != -1) {
                st.z0(28, 90 - (b3 & 255));
            } else {
                st.z0(28, -2);
            }
        } else {
            if (b2 == -2) {
                st.z0(27, -3);
            } else if (b2 != -1) {
                st.z0(27, 90 - (b2 & 255));
            } else {
                st.z0(27, -2);
            }
            if (b3 == -2) {
                st.z0(28, -3);
            } else if (b3 != -1) {
                st.z0(28, 90 - (b3 & 255));
            } else {
                st.z0(28, -2);
            }
        }
        if (pt.a()) {
        }
        l0.h0.u(bArr[i2 + 13] & 255);
    }

    @Override // k0.nt
    public void W2() {
        st.r0(l0.h0.f13103e);
        y0.g.f18089d.d(l0.h0.f13106h);
        y0.g.f18090e.d(l0.h0.f13106h);
        w0.e.f17810a.d(l0.h0.f13103e);
        w0.e.f17814e.d(l0.h0.f13103e);
        h0.d.f2523a.d(this.f10814o);
        h0.d.f2525c.d(this.f10814o);
        u0.c.f17383o.d(this.f10815p);
        u0.c.f17385q.d(this.f10816q);
        u0.c.f17384p.d(this.f10817r);
        if (this.f10808i != null) {
            App.c().unregisterReceiver(this.f10808i);
        }
        u0.c.f17381m.d(this.f10810k);
        l0.b0.p0(this.f10811l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 126) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x0142  */
    /* JADX WARN: Code duplicated, block: B:77:0x0146  */
    /* JADX WARN: Code duplicated, block: B:78:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x014f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0156  */
    /* JADX WARN: Code duplicated, block: B:81:0x015d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x016a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0171  */
    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        switch (i2) {
            case 0:
                if (iArr != null && iArr.length > 1) {
                    z.k.s(227, 2, 61, (byte) iArr[0], iArr[1]);
                    break;
                } else if (iArr != null && iArr.length > 0) {
                    a3(iArr[0], 0);
                    break;
                }
                break;
            case 1:
                if (iArr != null && iArr.length > 0) {
                    a3(1, iArr[0]);
                    break;
                }
                break;
            case 2:
                if (iArr != null && iArr.length > 0) {
                    a3(2, iArr[0]);
                    break;
                }
                break;
            case 3:
                if (iArr != null && iArr.length > 0) {
                    int i9 = pt.f9195c;
                    if (i9 >= 3 && i9 != 9) {
                        a3(26, iArr[0]);
                    } else {
                        a3(3, iArr[0]);
                    }
                    break;
                }
                break;
            case 4:
                if (iArr != null && iArr.length > 0) {
                    a3(4, iArr[0]);
                    break;
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    a3(5, iArr[0]);
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    a3(6, iArr[0]);
                    break;
                }
                break;
            case 7:
                if (iArr != null && iArr.length > 0) {
                    a3(7, iArr[0]);
                    break;
                }
                break;
            case 8:
                if (iArr != null && iArr.length > 0) {
                    a3(8, iArr[0]);
                    break;
                }
                break;
            case 9:
                if (iArr != null && iArr.length > 0) {
                    a3(9, iArr[0]);
                    break;
                }
                break;
            case 10:
                if (iArr != null && iArr.length > 0) {
                    a3(10, iArr[0]);
                    break;
                }
                break;
            case 11:
                if (iArr != null && iArr.length > 0 && iArr[0] != 0) {
                    a3(11, iArr[0]);
                    break;
                }
                break;
            case 12:
                int i10 = pt.f9203g[27];
                this.D = i10;
                int i11 = pt.f9195c;
                if (i11 < 3 || i11 == 9) {
                    if (iArr[0] != 0) {
                        if (i10 == -2) {
                            this.D = 31;
                        } else if (i10 == -3) {
                            i3 = 60;
                            this.D = 60;
                        } else {
                            i3 = 60;
                            this.D = i10 + 1;
                        }
                        if (i11 == 0) {
                            i4 = this.D;
                            if (i4 <= 30) {
                                a3(12, 254);
                            } else if (i4 >= i3) {
                                a3(12, i4);
                            } else {
                                a3(12, 255);
                            }
                        } else {
                            i5 = this.D;
                            if (i5 <= 30) {
                                a3(12, 255);
                            } else if (i5 >= i3) {
                                a3(12, 90 - i5);
                            } else {
                                a3(12, 254);
                            }
                        }
                        break;
                    } else if (i10 == -2) {
                        this.D = 30;
                    } else if (i10 == -3) {
                        this.D = 59;
                    } else {
                        this.D = i10 - 1;
                    }
                    i3 = 60;
                    if (i11 == 0) {
                        i4 = this.D;
                        if (i4 <= 30) {
                            a3(12, 254);
                        } else if (i4 >= i3) {
                            a3(12, i4);
                        } else {
                            a3(12, 255);
                        }
                    } else {
                        i5 = this.D;
                        if (i5 <= 30) {
                            a3(12, 255);
                        } else if (i5 >= i3) {
                            a3(12, 90 - i5);
                        } else {
                            a3(12, 254);
                        }
                    }
                } else if (iArr[0] != 0) {
                    a3(13, 0);
                } else {
                    a3(14, 0);
                }
                break;
            case 13:
                int i12 = pt.f9203g[28];
                this.D = i12;
                int i13 = pt.f9195c;
                if (i13 < 3 || i13 == 9) {
                    if (iArr[0] != 0) {
                        if (i12 == -2) {
                            this.D = 31;
                        } else if (i12 == -3) {
                            i6 = 60;
                            this.D = 60;
                        } else {
                            i6 = 60;
                            this.D = i12 + 1;
                        }
                        if (i13 == 0) {
                            i7 = this.D;
                            if (i7 <= 30) {
                                a3(13, 254);
                            } else if (i7 >= i6) {
                                a3(13, i7);
                            } else {
                                a3(13, 255);
                            }
                        } else {
                            i8 = this.D;
                            if (i8 <= 30) {
                                a3(13, 255);
                            } else if (i8 >= i6) {
                                a3(13, 90 - i8);
                            } else {
                                a3(13, 254);
                            }
                        }
                        break;
                    } else if (i12 == -2) {
                        this.D = 30;
                    } else if (i12 == -3) {
                        this.D = 59;
                    } else {
                        this.D = i12 - 1;
                    }
                    i6 = 60;
                    if (i13 == 0) {
                        i7 = this.D;
                        if (i7 <= 30) {
                            a3(13, 254);
                        } else if (i7 >= i6) {
                            a3(13, i7);
                        } else {
                            a3(13, 255);
                        }
                    } else {
                        i8 = this.D;
                        if (i8 <= 30) {
                            a3(13, 255);
                        } else if (i8 >= i6) {
                            a3(13, 90 - i8);
                        } else {
                            a3(13, 254);
                        }
                    }
                } else if (iArr[0] != 0) {
                    a3(15, 0);
                } else {
                    a3(16, 0);
                }
                break;
            case 14:
                if (iArr != null && iArr.length > 0) {
                    int i14 = pt.f9195c;
                    if (i14 >= 3 && i14 != 9) {
                        a3(3, iArr[0]);
                    } else {
                        a3(14, iArr[0]);
                    }
                    break;
                }
                break;
            case 16:
                if (T2(iArr, 2)) {
                    z.k.s(227, 2, 109, iArr[0], iArr[1]);
                }
                break;
            case 17:
                if (T2(iArr, 2)) {
                    z.k.s(227, 4, 111, iArr[0], iArr[1], 0, 0);
                }
                break;
        }
    }

    public final void a3(int i2, int i3) {
        byte b2 = (byte) i2;
        z.k.s(227, 2, 61, b2, 1);
        a.i.a0(100L);
        z.k.s(227, 2, 61, b2, 0);
    }

    public final int b3(int i2) {
        if (i2 > 360) {
            i2 %= MediaProperties.HEIGHT_360;
        }
        if (i2 < 0) {
            i2 = 360 - Math.abs(i2 % MediaProperties.HEIGHT_360);
        }
        double d2 = i2;
        if ((d2 <= 22.5d && i2 >= 0) || (d2 >= 337.5d && i2 <= 360)) {
            return 7;
        }
        if (d2 > 22.5d && d2 < 67.5d) {
            return 8;
        }
        if (d2 >= 67.5d && d2 <= 112.5d) {
            return 1;
        }
        if (d2 > 112.5d && d2 < 157.5d) {
            return 2;
        }
        if (d2 >= 157.5d && d2 <= 202.5d) {
            return 3;
        }
        if (d2 > 202.5d && d2 < 247.5d) {
            return 4;
        }
        if (d2 < 247.5d || d2 > 292.5d) {
            return (d2 <= 292.5d || d2 >= 337.5d) ? 15 : 6;
        }
        return 5;
    }

    public final void c3(int i2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[34];
        byte[] bytes = str.getBytes();
        iArr[0] = 227;
        iArr[1] = 31;
        iArr[2] = i2;
        int length = bytes.length <= 30 ? bytes.length : 30;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3 + 4] = bytes[i3];
        }
        z.k.s(iArr);
    }

    public final void d3() {
        int i2 = this.f10824y;
        if (i2 < 0 || i2 >= F.length) {
            return;
        }
        int i3 = this.f10820u * 10;
        int i4 = this.f10819t * 10;
        int i5 = this.f10822w;
        z.k.s(227, 19, 228, this.A, this.f10825z, (i3 >> 24) & 255, (i3 >> 16) & 255, (i3 >> 8) & 255, i3 & 255, this.f10823x, (i4 >> 24) & 255, (i4 >> 16) & 255, (i4 >> 8) & 255, i4 & 255, b3(this.f10821v), 0, 0, i5 / BatchedScanSettings.MAX_INTERVAL_SEC, (i5 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60, F[this.f10824y], 0, 0);
    }

    public final void n3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[35];
        iArr[0] = 227;
        iArr[1] = 32;
        iArr[2] = b2;
        int length = str.length() <= 15 ? str.length() : 15;
        for (int i2 = 0; i2 < length; i2++) {
            int iCodePointAt = str.codePointAt(i2);
            int i3 = i2 << 1;
            iArr[i3 + 3] = (iCodePointAt >> 8) & 255;
            iArr[i3 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public boolean o3(int i2) {
        return i2 == 3 || i2 == 4 || i2 == 5;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    public final void p3(String str) {
        if (str == null) {
            return;
        }
        int length = str.length() > 12 ? 12 : str.length();
        byte[] bArr = new byte[12];
        byte[] bytes = str.getBytes();
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = bytes[i2];
        }
        int i3 = h0.c.E;
        int i4 = 4;
        if (i3 == 0) {
            i4 = 6;
        } else if (i3 == 2) {
            i4 = 0;
        } else if (i3 == 3) {
            i4 = 2;
        } else if (i3 == 4) {
            i4 = 1;
        } else if (i3 != 5) {
            i4 = 6;
        }
        int i5 = (!o3(h0.c.F) || o3(h0.c.E)) ? i4 : 5;
        int[] iArr = new int[30];
        for (int i6 = 0; i6 < 30; i6++) {
            iArr[i6] = 0;
        }
        iArr[0] = -29;
        iArr[1] = 27;
        iArr[2] = -51;
        iArr[3] = i5;
        for (int i7 = 0; i7 < length; i7++) {
            int iCodePointAt = str.codePointAt(i7);
            int i8 = (i7 << 1) + 6;
            iArr[i8] = (iCodePointAt >> 8) & 255;
            iArr[i8 + 1] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }
}
