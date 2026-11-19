package com.android.internal.os;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.mtp.MtpConstants;
import android.net.NetworkStats;
import android.os.BatteryStats;
import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.text.format.DateUtils;
import android.util.Log;
import android.util.LogWriter;
import android.util.Printer;
import android.util.Slog;
import android.util.SparseArray;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.net.NetworkStatsFactory;
import com.google.android.collect.Sets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class BatteryStatsImpl extends BatteryStats {
    public static int Y0;
    public static int Z0;
    public boolean A;
    public long A0;
    public int B;
    public long B0;
    public long C;
    public long C0;
    public long D;
    public int D0;
    public long E;
    public int E0;
    public long F;
    public int F0;
    public long G;
    public int G0;
    public long H;
    public int H0;
    public long I;
    public final HashMap<String, g> I0;
    public long J;
    public final String[] J0;
    public long K;
    public final long[] K0;
    public long L;
    public final Map<String, d> L0;
    public boolean M;
    public HashMap<String, Integer> M0;
    public h N;
    public final NetworkStatsFactory N0;
    public int O;
    public NetworkStats O0;
    public final h[] P;

    @GuardedBy("this")
    public HashSet<String> P0;
    public c Q;

    @GuardedBy("this")
    public HashSet<String> Q0;
    public boolean R;
    public int R0;
    public h S;
    public int S0;
    public int T;
    public int T0;
    public int U;
    public int U0;
    public final h[] V;
    public int V0;
    public h W;
    public Parcel W0;
    public int X;
    public final ReentrantLock X0;
    public final h[] Y;
    public final e[] Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<j> f1051a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1052a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<h> f1053b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public h f1054b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<h> f1055c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1056c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<h> f1057d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f1058d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray<ArrayList<h>> f1059e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public h f1060e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<h> f1061f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1062f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<h> f1063g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public h f1064g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<h> f1065h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public BluetoothHeadset f1066h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<h> f1067i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f1068i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseArray<ArrayList<h>> f1069j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1070j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<h> f1071k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f1072k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList<Object> f1073l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f1074l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1075m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f1076m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1077n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f1078n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1079o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f1080o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Parcel f1081p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f1082p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final BatteryStats.HistoryItem f1083q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f1084q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final BatteryStats.HistoryItem f1085r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1086r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final BatteryStats.HistoryItem f1087s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1088s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1089t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f1090t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1091u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1092u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f1093v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f1094v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final BatteryStats.HistoryItem f1095w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1096w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public BatteryStats.HistoryItem f1097x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f1098x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BatteryStats.HistoryItem f1099y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f1100y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1101z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f1102z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final int[] f1049a1 = {5129, MtpConstants.RESPONSE_INVALID_OBJECT_HANDLE, 9, 9, 9, MtpConstants.RESPONSE_INVALID_OBJECT_HANDLE};

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final int[] f1050b1 = {4105, 8457, 265, 265, 265, 265, 8457};
    public static final Parcelable.Creator<BatteryStatsImpl> CREATOR = new a();

    public static class a implements Parcelable.Creator<BatteryStatsImpl> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BatteryStatsImpl createFromParcel(Parcel parcel) {
            return new BatteryStatsImpl(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BatteryStatsImpl[] newArray(int i2) {
            return new BatteryStatsImpl[i2];
        }
    }

    public static final class b extends i {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final j f1103k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f1104l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f1105m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1106n;

        public b(j jVar, int i2, ArrayList<Object> arrayList, boolean z2, Parcel parcel) {
            super(i2, arrayList, parcel);
            this.f1103k = jVar;
            this.f1104l = parcel.readLong();
            this.f1105m = parcel.readLong();
            this.f1106n = z2;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public int a() {
            return this.f1138c;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public long b(long j2) {
            long jE = e(SystemClock.elapsedRealtime() * 1000);
            if (jE <= 0) {
                return this.f1142g;
            }
            this.f1142g = jE;
            return jE;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public void d(Parcel parcel, long j2) {
            super.d(parcel, j2);
            parcel.writeLong(this.f1104l);
            parcel.writeLong(this.f1105m);
        }

        public final long e(long j2) {
            if (this.f1104l > 0) {
                return (this.f1144i + this.f1105m) - j2;
            }
            return 0L;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i, android.os.BatteryStats.Timer
        public void logState(Printer printer, String str) {
            super.logState(printer, str);
            printer.println(str + "mLastAddedTime=" + this.f1104l + " mLastAddedDuration=" + this.f1105m);
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1115c;

        public d(int i2, long j2, int i3) {
            this.f1113a = i2;
            this.f1114b = j2;
            this.f1115c = i3;
        }
    }

    public static class f extends c {
        public f(ArrayList<Object> arrayList, Parcel parcel) {
            super(arrayList, parcel);
        }
    }

    public final class j extends BatteryStats.Uid {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h f1148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public h f1150e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1151f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public h f1152g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1155j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public h f1156k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f1157l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public h f1158m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1159n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public h f1160o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public h f1161p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public b f1162q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public c[] f1163r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public e[] f1164s;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1153h = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final HashMap<String, d> f1165t = new HashMap<>();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final HashMap<Integer, c> f1166u = new HashMap<>();

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final HashMap<String, b> f1167v = new HashMap<>();

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final HashMap<String, a> f1168w = new HashMap<>();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final SparseArray<BatteryStats.Uid.Pid> f1169x = new SparseArray<>();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public h[] f1154i = new h[5];

        public final class a extends BatteryStats.Uid.Pkg {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1171a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1172b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f1173c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f1174d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final HashMap<String, BatteryStatsUidPkgServC0020a> f1175e = new HashMap<>();

            /* JADX INFO: renamed from: com.android.internal.os.BatteryStatsImpl$j$a$a, reason: collision with other inner class name */
            public final class BatteryStatsUidPkgServC0020a extends BatteryStats.Uid.Pkg.Serv {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public long f1177a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public long f1178b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public boolean f1179c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f1180d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public long f1181e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public long f1182f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public boolean f1183g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public int f1184h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public long f1185i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public int f1186j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public int f1187k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public long f1188l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public int f1189m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                public int f1190n;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                public long f1191o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                public int f1192p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                public int f1193q;

                public BatteryStatsUidPkgServC0020a() {
                    super();
                    BatteryStatsImpl.this.f1073l.add(this);
                }

                public long a(long j2) {
                    return !this.f1179c ? this.f1177a : (this.f1177a + j2) - this.f1178b;
                }

                public void b(Parcel parcel) {
                    this.f1177a = parcel.readLong();
                    this.f1178b = parcel.readLong();
                    this.f1179c = parcel.readInt() != 0;
                    this.f1180d = parcel.readInt();
                    this.f1181e = parcel.readLong();
                    this.f1182f = parcel.readLong();
                    this.f1183g = parcel.readInt() != 0;
                    this.f1184h = parcel.readInt();
                    this.f1185i = parcel.readLong();
                    this.f1186j = parcel.readInt();
                    this.f1187k = parcel.readInt();
                    this.f1188l = 0L;
                    this.f1189m = 0;
                    this.f1190n = 0;
                    this.f1191o = parcel.readLong();
                    this.f1192p = parcel.readInt();
                    this.f1193q = parcel.readInt();
                }

                public void c(Parcel parcel) {
                    parcel.writeLong(this.f1177a);
                    parcel.writeLong(this.f1178b);
                    parcel.writeInt(this.f1179c ? 1 : 0);
                    parcel.writeInt(this.f1180d);
                    parcel.writeLong(this.f1181e);
                    parcel.writeLong(this.f1182f);
                    parcel.writeInt(this.f1183g ? 1 : 0);
                    parcel.writeInt(this.f1184h);
                    parcel.writeLong(this.f1185i);
                    parcel.writeInt(this.f1186j);
                    parcel.writeInt(this.f1187k);
                    parcel.writeLong(this.f1191o);
                    parcel.writeInt(this.f1192p);
                    parcel.writeInt(this.f1193q);
                }

                @Override // android.os.BatteryStats.Uid.Pkg.Serv
                public int getLaunches(int i2) {
                    int i3;
                    if (i2 == 1) {
                        return this.f1190n;
                    }
                    int i4 = this.f1184h;
                    if (i2 == 2) {
                        i3 = this.f1187k;
                    } else {
                        if (i2 != 3) {
                            return i4;
                        }
                        i3 = this.f1193q;
                    }
                    return i4 - i3;
                }

                @Override // android.os.BatteryStats.Uid.Pkg.Serv
                public long getStartTime(long j2, int i2) {
                    long j3;
                    if (i2 == 1) {
                        return this.f1188l;
                    }
                    long jA = a(j2);
                    if (i2 == 2) {
                        j3 = this.f1185i;
                    } else {
                        if (i2 != 3) {
                            return jA;
                        }
                        j3 = this.f1191o;
                    }
                    return jA - j3;
                }

                @Override // android.os.BatteryStats.Uid.Pkg.Serv
                public int getStarts(int i2) {
                    int i3;
                    if (i2 == 1) {
                        return this.f1189m;
                    }
                    int i4 = this.f1180d;
                    if (i2 == 2) {
                        i3 = this.f1186j;
                    } else {
                        if (i2 != 3) {
                            return i4;
                        }
                        i3 = this.f1192p;
                    }
                    return i4 - i3;
                }
            }

            public a() {
                BatteryStatsImpl.this.f1073l.add(this);
            }

            public void a(Parcel parcel) {
                this.f1171a = parcel.readInt();
                this.f1172b = parcel.readInt();
                this.f1173c = 0;
                this.f1174d = parcel.readInt();
                int i2 = parcel.readInt();
                this.f1175e.clear();
                for (int i3 = 0; i3 < i2; i3++) {
                    String string = parcel.readString();
                    BatteryStatsUidPkgServC0020a batteryStatsUidPkgServC0020a = new BatteryStatsUidPkgServC0020a();
                    this.f1175e.put(string, batteryStatsUidPkgServC0020a);
                    batteryStatsUidPkgServC0020a.b(parcel);
                }
            }

            public void b(Parcel parcel) {
                parcel.writeInt(this.f1171a);
                parcel.writeInt(this.f1172b);
                parcel.writeInt(this.f1174d);
                parcel.writeInt(this.f1175e.size());
                for (Map.Entry<String, BatteryStatsUidPkgServC0020a> entry : this.f1175e.entrySet()) {
                    parcel.writeString(entry.getKey());
                    entry.getValue().c(parcel);
                }
            }

            @Override // android.os.BatteryStats.Uid.Pkg
            public Map<String, ? extends BatteryStats.Uid.Pkg.Serv> getServiceStats() {
                return this.f1175e;
            }

            @Override // android.os.BatteryStats.Uid.Pkg
            public int getWakeups(int i2) {
                int i3;
                if (i2 == 1) {
                    return this.f1173c;
                }
                int i4 = this.f1171a;
                if (i2 == 2) {
                    i3 = this.f1172b;
                } else {
                    if (i2 != 3) {
                        return i4;
                    }
                    i3 = this.f1174d;
                }
                return i4 - i3;
            }
        }

        public final class b extends BatteryStats.Uid.Proc {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public long f1195a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public long f1196b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f1197c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f1198d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f1199e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f1200f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public long f1201g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f1202h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public long f1203i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public long f1204j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public long f1205k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f1206l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public long f1207m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public long f1208n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public long f1209o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public int f1210p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public f[] f1211q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public ArrayList<BatteryStats.Uid.Proc.ExcessivePower> f1212r;

            public b() {
                BatteryStatsImpl.this.f1073l.add(this);
                this.f1211q = new f[BatteryStatsImpl.this.getCpuSpeedSteps()];
            }

            public boolean a(Parcel parcel) {
                int i2 = parcel.readInt();
                if (i2 == 0) {
                    this.f1212r = null;
                    return true;
                }
                if (i2 > 10000) {
                    Slog.w("BatteryStatsImpl", "File corrupt: too many excessive power entries " + i2);
                    return false;
                }
                this.f1212r = new ArrayList<>();
                for (int i3 = 0; i3 < i2; i3++) {
                    BatteryStats.Uid.Proc.ExcessivePower excessivePower = new BatteryStats.Uid.Proc.ExcessivePower();
                    excessivePower.type = parcel.readInt();
                    excessivePower.overTime = parcel.readLong();
                    excessivePower.usedTime = parcel.readLong();
                    this.f1212r.add(excessivePower);
                }
                return true;
            }

            public void b(Parcel parcel) {
                this.f1195a = parcel.readLong();
                this.f1196b = parcel.readLong();
                this.f1197c = parcel.readLong();
                this.f1198d = parcel.readInt();
                this.f1199e = parcel.readLong();
                this.f1200f = parcel.readLong();
                this.f1201g = parcel.readLong();
                this.f1202h = parcel.readInt();
                this.f1203i = 0L;
                this.f1204j = 0L;
                this.f1205k = 0L;
                this.f1206l = 0;
                this.f1207m = parcel.readLong();
                this.f1208n = parcel.readLong();
                this.f1209o = parcel.readLong();
                this.f1210p = parcel.readInt();
                int i2 = parcel.readInt();
                int cpuSpeedSteps = BatteryStatsImpl.this.getCpuSpeedSteps();
                if (i2 >= cpuSpeedSteps) {
                    cpuSpeedSteps = i2;
                }
                this.f1211q = new f[cpuSpeedSteps];
                for (int i3 = 0; i3 < i2; i3++) {
                    if (parcel.readInt() != 0) {
                        this.f1211q[i3] = new f(BatteryStatsImpl.this.f1073l, parcel);
                    }
                }
                a(parcel);
            }

            public void c(Parcel parcel) {
                ArrayList<BatteryStats.Uid.Proc.ExcessivePower> arrayList = this.f1212r;
                if (arrayList == null) {
                    parcel.writeInt(0);
                    return;
                }
                int size = arrayList.size();
                parcel.writeInt(size);
                for (int i2 = 0; i2 < size; i2++) {
                    BatteryStats.Uid.Proc.ExcessivePower excessivePower = this.f1212r.get(i2);
                    parcel.writeInt(excessivePower.type);
                    parcel.writeLong(excessivePower.overTime);
                    parcel.writeLong(excessivePower.usedTime);
                }
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public int countExcessivePowers() {
                ArrayList<BatteryStats.Uid.Proc.ExcessivePower> arrayList = this.f1212r;
                if (arrayList != null) {
                    return arrayList.size();
                }
                return 0;
            }

            public void d(Parcel parcel) {
                parcel.writeLong(this.f1195a);
                parcel.writeLong(this.f1196b);
                parcel.writeLong(this.f1197c);
                parcel.writeInt(this.f1198d);
                parcel.writeLong(this.f1199e);
                parcel.writeLong(this.f1200f);
                parcel.writeLong(this.f1201g);
                parcel.writeInt(this.f1202h);
                parcel.writeLong(this.f1207m);
                parcel.writeLong(this.f1208n);
                parcel.writeLong(this.f1209o);
                parcel.writeInt(this.f1210p);
                parcel.writeInt(this.f1211q.length);
                int i2 = 0;
                while (true) {
                    f[] fVarArr = this.f1211q;
                    if (i2 >= fVarArr.length) {
                        c(parcel);
                        return;
                    }
                    f fVar = fVarArr[i2];
                    if (fVar != null) {
                        parcel.writeInt(1);
                        fVar.b(parcel);
                    } else {
                        parcel.writeInt(0);
                    }
                    i2++;
                }
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public BatteryStats.Uid.Proc.ExcessivePower getExcessivePower(int i2) {
                ArrayList<BatteryStats.Uid.Proc.ExcessivePower> arrayList = this.f1212r;
                if (arrayList != null) {
                    return arrayList.get(i2);
                }
                return null;
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public long getForegroundTime(int i2) {
                long j2;
                if (i2 == 1) {
                    return this.f1205k;
                }
                long j3 = this.f1197c;
                if (i2 == 2) {
                    j2 = this.f1201g;
                } else {
                    if (i2 != 3) {
                        return j3;
                    }
                    j2 = this.f1209o;
                }
                return j3 - j2;
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public int getStarts(int i2) {
                int i3;
                if (i2 == 1) {
                    return this.f1206l;
                }
                int i4 = this.f1198d;
                if (i2 == 2) {
                    i3 = this.f1202h;
                } else {
                    if (i2 != 3) {
                        return i4;
                    }
                    i3 = this.f1210p;
                }
                return i4 - i3;
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public long getSystemTime(int i2) {
                long j2;
                if (i2 == 1) {
                    return this.f1204j;
                }
                long j3 = this.f1196b;
                if (i2 == 2) {
                    j2 = this.f1200f;
                } else {
                    if (i2 != 3) {
                        return j3;
                    }
                    j2 = this.f1208n;
                }
                return j3 - j2;
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public long getTimeAtCpuSpeedStep(int i2, int i3) {
                f fVar;
                f[] fVarArr = this.f1211q;
                if (i2 >= fVarArr.length || (fVar = fVarArr[i2]) == null) {
                    return 0L;
                }
                return fVar.getCountLocked(i3);
            }

            @Override // android.os.BatteryStats.Uid.Proc
            public long getUserTime(int i2) {
                long j2;
                if (i2 == 1) {
                    return this.f1203i;
                }
                long j3 = this.f1195a;
                if (i2 == 2) {
                    j2 = this.f1199e;
                } else {
                    if (i2 != 3) {
                        return j3;
                    }
                    j2 = this.f1207m;
                }
                return j3 - j2;
            }
        }

        public final class c extends BatteryStats.Uid.Sensor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f1214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public h f1215b;

            public c(int i2) {
                this.f1214a = i2;
            }

            @Override // android.os.BatteryStats.Uid.Sensor
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i getSensorTime() {
                return this.f1215b;
            }

            public void b(ArrayList<Object> arrayList, Parcel parcel) {
                this.f1215b = c(arrayList, parcel);
            }

            public final h c(ArrayList<Object> arrayList, Parcel parcel) {
                if (parcel.readInt() == 0) {
                    return null;
                }
                ArrayList<h> arrayList2 = BatteryStatsImpl.this.f1059e.get(this.f1214a);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    BatteryStatsImpl.this.f1059e.put(this.f1214a, arrayList2);
                }
                return new h(j.this, 0, arrayList2, arrayList, parcel);
            }

            public void d(Parcel parcel, long j2) {
                i.c(parcel, this.f1215b, j2);
            }

            @Override // android.os.BatteryStats.Uid.Sensor
            public int getHandle() {
                return this.f1214a;
            }
        }

        public final class d extends BatteryStats.Uid.Wakelock {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public h f1217a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public h f1218b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public h f1219c;

            public d() {
            }

            @Override // android.os.BatteryStats.Uid.Wakelock
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i getWakeTime(int i2) {
                if (i2 == 0) {
                    return this.f1217a;
                }
                if (i2 == 1) {
                    return this.f1218b;
                }
                if (i2 == 2) {
                    return this.f1219c;
                }
                throw new IllegalArgumentException("type = " + i2);
            }

            public void b(ArrayList<Object> arrayList, Parcel parcel) {
                this.f1217a = c(0, BatteryStatsImpl.this.f1053b, arrayList, parcel);
                this.f1218b = c(1, BatteryStatsImpl.this.f1055c, arrayList, parcel);
                this.f1219c = c(2, BatteryStatsImpl.this.f1057d, arrayList, parcel);
            }

            public final h c(int i2, ArrayList<h> arrayList, ArrayList<Object> arrayList2, Parcel parcel) {
                if (parcel.readInt() == 0) {
                    return null;
                }
                return new h(j.this, i2, arrayList, arrayList2, parcel);
            }

            public void d(Parcel parcel, long j2) {
                i.c(parcel, this.f1217a, j2);
                i.c(parcel, this.f1218b, j2);
                i.c(parcel, this.f1219c, j2);
            }
        }

        public j(int i2) {
            this.f1146a = i2;
            this.f1148c = new h(this, 4, BatteryStatsImpl.this.f1061f, BatteryStatsImpl.this.f1073l);
            this.f1150e = new h(this, 5, BatteryStatsImpl.this.f1063g, BatteryStatsImpl.this.f1073l);
            this.f1152g = new h(this, 6, BatteryStatsImpl.this.f1067i, BatteryStatsImpl.this.f1073l);
            this.f1156k = new h(this, 7, BatteryStatsImpl.this.f1065h, BatteryStatsImpl.this.f1073l);
        }

        public h a() {
            if (this.f1158m == null) {
                this.f1158m = new h(this, 7, null, BatteryStatsImpl.this.f1073l);
            }
            return this.f1158m;
        }

        public h b() {
            if (this.f1161p == null) {
                this.f1161p = new h(this, 10, null, BatteryStatsImpl.this.f1073l);
            }
            return this.f1161p;
        }

        public h c() {
            if (this.f1160o == null) {
                this.f1160o = new h(this, 8, null, BatteryStatsImpl.this.f1073l);
            }
            return this.f1160o;
        }

        @Override // android.os.BatteryStats.Uid
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public i getForegroundActivityTimer() {
            return this.f1161p;
        }

        @Override // android.os.BatteryStats.Uid
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public i getVibratorOnTimer() {
            return this.f1162q;
        }

        public void f() {
            this.f1164s = new e[4];
            for (int i2 = 0; i2 < 4; i2++) {
                this.f1164s[i2] = new e(BatteryStatsImpl.this.f1073l);
            }
        }

        public void g() {
            this.f1163r = new c[3];
            for (int i2 = 0; i2 < 3; i2++) {
                this.f1163r[i2] = new c(BatteryStatsImpl.this.f1073l);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public long getAudioTurnedOnTime(long j2, int i2) {
            h hVar = this.f1158m;
            if (hVar == null) {
                return 0L;
            }
            return hVar.getTotalTimeLocked(j2, i2);
        }

        @Override // android.os.BatteryStats.Uid
        public long getFullWifiLockTime(long j2, int i2) {
            h hVar = this.f1150e;
            if (hVar == null) {
                return 0L;
            }
            return hVar.getTotalTimeLocked(j2, i2);
        }

        @Override // android.os.BatteryStats.Uid
        public long getNetworkActivityCount(int i2, int i3) {
            e[] eVarArr = this.f1164s;
            if (eVarArr == null || i2 < 0 || i2 >= eVarArr.length) {
                return 0L;
            }
            return eVarArr[i2].b(i3);
        }

        @Override // android.os.BatteryStats.Uid
        public Map<String, ? extends BatteryStats.Uid.Pkg> getPackageStats() {
            return this.f1168w;
        }

        @Override // android.os.BatteryStats.Uid
        public SparseArray<? extends BatteryStats.Uid.Pid> getPidStats() {
            return this.f1169x;
        }

        @Override // android.os.BatteryStats.Uid
        public Map<String, ? extends BatteryStats.Uid.Proc> getProcessStats() {
            return this.f1167v;
        }

        @Override // android.os.BatteryStats.Uid
        public Map<Integer, ? extends BatteryStats.Uid.Sensor> getSensorStats() {
            return this.f1166u;
        }

        @Override // android.os.BatteryStats.Uid
        public int getUid() {
            return this.f1146a;
        }

        @Override // android.os.BatteryStats.Uid
        public int getUserActivityCount(int i2, int i3) {
            c[] cVarArr = this.f1163r;
            if (cVarArr == null) {
                return 0;
            }
            return cVarArr[i2].getCountLocked(i3);
        }

        @Override // android.os.BatteryStats.Uid
        public long getVideoTurnedOnTime(long j2, int i2) {
            h hVar = this.f1160o;
            if (hVar == null) {
                return 0L;
            }
            return hVar.getTotalTimeLocked(j2, i2);
        }

        @Override // android.os.BatteryStats.Uid
        public Map<String, ? extends BatteryStats.Uid.Wakelock> getWakelockStats() {
            return this.f1165t;
        }

        @Override // android.os.BatteryStats.Uid
        public long getWifiBatchedScanTime(int i2, long j2, int i3) {
            if (i2 < 0 || i2 >= 5) {
                return 0L;
            }
            h[] hVarArr = this.f1154i;
            if (hVarArr[i2] == null) {
                return 0L;
            }
            return hVarArr[i2].getTotalTimeLocked(j2, i3);
        }

        @Override // android.os.BatteryStats.Uid
        public long getWifiMulticastTime(long j2, int i2) {
            h hVar = this.f1156k;
            if (hVar == null) {
                return 0L;
            }
            return hVar.getTotalTimeLocked(j2, i2);
        }

        @Override // android.os.BatteryStats.Uid
        public long getWifiRunningTime(long j2, int i2) {
            h hVar = this.f1148c;
            if (hVar == null) {
                return 0L;
            }
            return hVar.getTotalTimeLocked(j2, i2);
        }

        @Override // android.os.BatteryStats.Uid
        public long getWifiScanTime(long j2, int i2) {
            h hVar = this.f1152g;
            if (hVar == null) {
                return 0L;
            }
            return hVar.getTotalTimeLocked(j2, i2);
        }

        public void h(int i2, Parcel parcel) {
            if (i2 < 0 || i2 >= 5) {
                return;
            }
            ArrayList<h> arrayList = BatteryStatsImpl.this.f1069j.get(i2);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                BatteryStatsImpl.this.f1069j.put(i2, arrayList);
            }
            ArrayList<h> arrayList2 = arrayList;
            if (parcel == null) {
                this.f1154i[i2] = new h(this, 11, arrayList2, BatteryStatsImpl.this.f1073l);
            } else {
                this.f1154i[i2] = new h(this, 11, arrayList2, BatteryStatsImpl.this.f1073l, parcel);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public boolean hasNetworkActivity() {
            return this.f1164s != null;
        }

        @Override // android.os.BatteryStats.Uid
        public boolean hasUserActivity() {
            return this.f1163r != null;
        }

        public void i(int i2, long j2) {
            if (this.f1164s == null) {
                f();
            }
            if (i2 >= 0 && i2 < 4) {
                this.f1164s[i2].a(j2);
                return;
            }
            Slog.w("BatteryStatsImpl", "Unknown network activity type " + i2 + " was specified.", new Throwable());
        }

        public void j(ArrayList<Object> arrayList, Parcel parcel) {
            int i2 = parcel.readInt();
            this.f1165t.clear();
            for (int i3 = 0; i3 < i2; i3++) {
                String string = parcel.readString();
                d dVar = new d();
                dVar.b(arrayList, parcel);
                this.f1165t.put(string, dVar);
            }
            int i4 = parcel.readInt();
            this.f1166u.clear();
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = parcel.readInt();
                c cVar = new c(i6);
                cVar.b(BatteryStatsImpl.this.f1073l, parcel);
                this.f1166u.put(Integer.valueOf(i6), cVar);
            }
            int i7 = parcel.readInt();
            this.f1167v.clear();
            for (int i8 = 0; i8 < i7; i8++) {
                String string2 = parcel.readString();
                b bVar = new b();
                bVar.b(parcel);
                this.f1167v.put(string2, bVar);
            }
            int i9 = parcel.readInt();
            this.f1168w.clear();
            for (int i10 = 0; i10 < i9; i10++) {
                String string3 = parcel.readString();
                a aVar = new a();
                aVar.a(parcel);
                this.f1168w.put(string3, aVar);
            }
            this.f1147b = false;
            if (parcel.readInt() != 0) {
                BatteryStatsImpl batteryStatsImpl = BatteryStatsImpl.this;
                this.f1148c = new h(this, 4, batteryStatsImpl.f1061f, batteryStatsImpl.f1073l, parcel);
            } else {
                this.f1148c = null;
            }
            this.f1149d = false;
            if (parcel.readInt() != 0) {
                BatteryStatsImpl batteryStatsImpl2 = BatteryStatsImpl.this;
                this.f1150e = new h(this, 5, batteryStatsImpl2.f1063g, batteryStatsImpl2.f1073l, parcel);
            } else {
                this.f1150e = null;
            }
            this.f1151f = false;
            if (parcel.readInt() != 0) {
                BatteryStatsImpl batteryStatsImpl3 = BatteryStatsImpl.this;
                this.f1152g = new h(this, 6, batteryStatsImpl3.f1067i, batteryStatsImpl3.f1073l, parcel);
            } else {
                this.f1152g = null;
            }
            this.f1153h = -1;
            for (int i11 = 0; i11 < 5; i11++) {
                if (parcel.readInt() != 0) {
                    h(i11, parcel);
                } else {
                    this.f1154i[i11] = null;
                }
            }
            this.f1155j = false;
            if (parcel.readInt() != 0) {
                BatteryStatsImpl batteryStatsImpl4 = BatteryStatsImpl.this;
                this.f1156k = new h(this, 7, batteryStatsImpl4.f1065h, batteryStatsImpl4.f1073l, parcel);
            } else {
                this.f1156k = null;
            }
            this.f1157l = false;
            if (parcel.readInt() != 0) {
                this.f1158m = new h(this, 7, null, BatteryStatsImpl.this.f1073l, parcel);
            } else {
                this.f1158m = null;
            }
            this.f1159n = false;
            if (parcel.readInt() != 0) {
                this.f1160o = new h(this, 8, null, BatteryStatsImpl.this.f1073l, parcel);
            } else {
                this.f1160o = null;
            }
            if (parcel.readInt() != 0) {
                this.f1161p = new h(this, 10, null, BatteryStatsImpl.this.f1073l, parcel);
            } else {
                this.f1161p = null;
            }
            if (parcel.readInt() != 0) {
                BatteryStatsImpl batteryStatsImpl5 = BatteryStatsImpl.this;
                this.f1162q = new b(this, 9, batteryStatsImpl5.f1073l, batteryStatsImpl5.f1070j0, parcel);
            } else {
                this.f1162q = null;
            }
            if (parcel.readInt() != 0) {
                this.f1163r = new c[3];
                for (int i12 = 0; i12 < 3; i12++) {
                    this.f1163r[i12] = new c(BatteryStatsImpl.this.f1073l, parcel);
                }
            } else {
                this.f1163r = null;
            }
            if (parcel.readInt() == 0) {
                this.f1164s = null;
                return;
            }
            this.f1164s = new e[4];
            for (int i13 = 0; i13 < 4; i13++) {
                this.f1164s[i13] = new e(BatteryStatsImpl.this.f1073l, parcel);
            }
        }

        public void k(Parcel parcel, long j2) {
            parcel.writeInt(this.f1165t.size());
            for (Map.Entry<String, d> entry : this.f1165t.entrySet()) {
                parcel.writeString(entry.getKey());
                entry.getValue().d(parcel, j2);
            }
            parcel.writeInt(this.f1166u.size());
            for (Map.Entry<Integer, c> entry2 : this.f1166u.entrySet()) {
                parcel.writeInt(entry2.getKey().intValue());
                entry2.getValue().d(parcel, j2);
            }
            parcel.writeInt(this.f1167v.size());
            for (Map.Entry<String, b> entry3 : this.f1167v.entrySet()) {
                parcel.writeString(entry3.getKey());
                entry3.getValue().d(parcel);
            }
            parcel.writeInt(this.f1168w.size());
            for (Map.Entry<String, a> entry4 : this.f1168w.entrySet()) {
                parcel.writeString(entry4.getKey());
                entry4.getValue().b(parcel);
            }
            if (this.f1148c != null) {
                parcel.writeInt(1);
                this.f1148c.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1150e != null) {
                parcel.writeInt(1);
                this.f1150e.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1152g != null) {
                parcel.writeInt(1);
                this.f1152g.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            for (int i2 = 0; i2 < 5; i2++) {
                if (this.f1154i[i2] != null) {
                    parcel.writeInt(1);
                    this.f1154i[i2].d(parcel, j2);
                } else {
                    parcel.writeInt(0);
                }
            }
            if (this.f1156k != null) {
                parcel.writeInt(1);
                this.f1156k.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1158m != null) {
                parcel.writeInt(1);
                this.f1158m.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1160o != null) {
                parcel.writeInt(1);
                this.f1160o.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1161p != null) {
                parcel.writeInt(1);
                this.f1161p.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1162q != null) {
                parcel.writeInt(1);
                this.f1162q.d(parcel, j2);
            } else {
                parcel.writeInt(0);
            }
            if (this.f1163r != null) {
                parcel.writeInt(1);
                for (int i3 = 0; i3 < 3; i3++) {
                    this.f1163r[i3].b(parcel);
                }
            } else {
                parcel.writeInt(0);
            }
            if (this.f1164s == null) {
                parcel.writeInt(0);
                return;
            }
            parcel.writeInt(1);
            for (int i4 = 0; i4 < 4; i4++) {
                this.f1164s[i4].c(parcel);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteActivityPausedLocked() {
            h hVar = this.f1161p;
            if (hVar != null) {
                hVar.g(BatteryStatsImpl.this);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteActivityResumedLocked() {
            b().f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteAudioTurnedOffLocked() {
            if (this.f1157l) {
                this.f1157l = false;
                h hVar = this.f1158m;
                if (hVar != null) {
                    hVar.g(BatteryStatsImpl.this);
                }
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteAudioTurnedOnLocked() {
            if (this.f1157l) {
                return;
            }
            this.f1157l = true;
            a().f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteFullWifiLockAcquiredLocked() {
            if (this.f1149d) {
                return;
            }
            this.f1149d = true;
            if (this.f1150e == null) {
                BatteryStatsImpl batteryStatsImpl = BatteryStatsImpl.this;
                this.f1150e = new h(this, 5, batteryStatsImpl.f1063g, batteryStatsImpl.f1073l);
            }
            this.f1150e.f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteFullWifiLockReleasedLocked() {
            if (this.f1149d) {
                this.f1149d = false;
                this.f1150e.g(BatteryStatsImpl.this);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteUserActivityLocked(int i2) {
            if (this.f1163r == null) {
                g();
            }
            if (i2 >= 0 && i2 < 3) {
                this.f1163r[i2].a();
                return;
            }
            Slog.w("BatteryStatsImpl", "Unknown user activity type " + i2 + " was specified.", new Throwable());
        }

        @Override // android.os.BatteryStats.Uid
        public void noteVideoTurnedOffLocked() {
            if (this.f1159n) {
                this.f1159n = false;
                h hVar = this.f1160o;
                if (hVar != null) {
                    hVar.g(BatteryStatsImpl.this);
                }
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteVideoTurnedOnLocked() {
            if (this.f1159n) {
                return;
            }
            this.f1159n = true;
            c().f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiBatchedScanStartedLocked(int i2) {
            int i3 = 0;
            while (i2 > 8 && i3 < 5) {
                i2 >>= 3;
                i3++;
            }
            int i4 = this.f1153h;
            if (i4 == i3) {
                return;
            }
            if (i4 != -1) {
                this.f1154i[i4].g(BatteryStatsImpl.this);
            }
            this.f1153h = i3;
            if (this.f1154i[i3] == null) {
                h(i3, null);
            }
            this.f1154i[i3].f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiBatchedScanStoppedLocked() {
            int i2 = this.f1153h;
            if (i2 != -1) {
                this.f1154i[i2].g(BatteryStatsImpl.this);
                this.f1153h = -1;
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiMulticastDisabledLocked() {
            if (this.f1155j) {
                this.f1155j = false;
                this.f1156k.g(BatteryStatsImpl.this);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiMulticastEnabledLocked() {
            if (this.f1155j) {
                return;
            }
            this.f1155j = true;
            if (this.f1156k == null) {
                BatteryStatsImpl batteryStatsImpl = BatteryStatsImpl.this;
                this.f1156k = new h(this, 7, batteryStatsImpl.f1065h, batteryStatsImpl.f1073l);
            }
            this.f1156k.f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiRunningLocked() {
            if (this.f1147b) {
                return;
            }
            this.f1147b = true;
            if (this.f1148c == null) {
                BatteryStatsImpl batteryStatsImpl = BatteryStatsImpl.this;
                this.f1148c = new h(this, 4, batteryStatsImpl.f1061f, batteryStatsImpl.f1073l);
            }
            this.f1148c.f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiScanStartedLocked() {
            if (this.f1151f) {
                return;
            }
            this.f1151f = true;
            if (this.f1152g == null) {
                BatteryStatsImpl batteryStatsImpl = BatteryStatsImpl.this;
                this.f1152g = new h(this, 6, batteryStatsImpl.f1067i, batteryStatsImpl.f1073l);
            }
            this.f1152g.f(BatteryStatsImpl.this);
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiScanStoppedLocked() {
            if (this.f1151f) {
                this.f1151f = false;
                this.f1152g.g(BatteryStatsImpl.this);
            }
        }

        @Override // android.os.BatteryStats.Uid
        public void noteWifiStoppedLocked() {
            if (this.f1147b) {
                this.f1147b = false;
                this.f1148c.g(BatteryStatsImpl.this);
            }
        }
    }

    public BatteryStatsImpl() {
        this.f1051a = new SparseArray<>();
        this.f1053b = new ArrayList<>();
        this.f1055c = new ArrayList<>();
        this.f1057d = new ArrayList<>();
        this.f1059e = new SparseArray<>();
        this.f1061f = new ArrayList<>();
        this.f1063g = new ArrayList<>();
        this.f1065h = new ArrayList<>();
        this.f1067i = new ArrayList<>();
        this.f1069j = new SparseArray<>();
        this.f1071k = new ArrayList<>();
        this.f1073l = new ArrayList<>();
        this.f1077n = false;
        this.f1079o = true;
        this.f1081p = Parcel.obtain();
        this.f1083q = new BatteryStats.HistoryItem();
        this.f1085r = new BatteryStats.HistoryItem();
        this.f1087s = new BatteryStats.HistoryItem();
        this.f1089t = -1;
        this.f1091u = false;
        this.f1093v = 0L;
        this.f1095w = new BatteryStats.HistoryItem();
        this.O = -1;
        this.P = new h[5];
        this.T = -1;
        this.U = -1;
        this.V = new h[5];
        this.X = -1;
        this.Y = new h[17];
        this.Z = new e[4];
        this.f1056c0 = -1;
        this.A0 = 0L;
        this.E0 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.I0 = new HashMap<>();
        this.J0 = new String[3];
        this.K0 = new long[3];
        this.L0 = new HashMap();
        this.M0 = new HashMap<>();
        this.N0 = new NetworkStatsFactory();
        this.P0 = Sets.newHashSet();
        this.Q0 = Sets.newHashSet();
        this.R0 = 0;
        this.S0 = 0;
        this.T0 = 0;
        this.U0 = 0;
        this.V0 = 0;
        this.W0 = null;
        this.X0 = new ReentrantLock();
    }

    public void a() {
        this.f1075m = 0L;
        this.f1093v = 0L;
        this.f1081p.setDataSize(0);
        this.f1081p.setDataPosition(0);
        this.f1081p.setDataCapacity(65536);
        this.f1085r.cmd = (byte) 0;
        this.f1083q.cmd = (byte) 0;
        this.f1089t = -1;
        this.f1091u = false;
    }

    public long b(long j2) {
        long j3 = this.f1076m0;
        return this.f1070j0 ? j3 + (j2 - this.f1078n0) : j3;
    }

    public long c(long j2) {
        long j3 = this.f1072k0;
        return this.f1070j0 ? j3 + (j2 - this.f1074l0) : j3;
    }

    @Override // android.os.BatteryStats
    public long computeBatteryRealtime(long j2, int i2) {
        if (i2 == 0) {
            return this.E + b(j2);
        }
        if (i2 == 1) {
            return this.F;
        }
        if (i2 == 2) {
            return b(j2);
        }
        if (i2 != 3) {
            return 0L;
        }
        return b(j2) - this.f1082p0;
    }

    @Override // android.os.BatteryStats
    public long computeBatteryUptime(long j2, int i2) {
        if (i2 == 0) {
            return this.C + getBatteryUptime(j2);
        }
        if (i2 == 1) {
            return this.D;
        }
        if (i2 == 2) {
            return getBatteryUptime(j2);
        }
        if (i2 != 3) {
            return 0L;
        }
        return c(j2) - this.f1080o0;
    }

    @Override // android.os.BatteryStats
    public long computeRealtime(long j2, int i2) {
        long j3;
        if (i2 == 0) {
            return this.J + (j2 - this.K);
        }
        if (i2 == 1) {
            return this.L;
        }
        if (i2 == 2) {
            j3 = this.K;
        } else {
            if (i2 != 3) {
                return 0L;
            }
            j3 = this.f1078n0;
        }
        return j2 - j3;
    }

    @Override // android.os.BatteryStats
    public long computeUptime(long j2, int i2) {
        long j3;
        if (i2 == 0) {
            return this.G + (j2 - this.H);
        }
        if (i2 == 1) {
            return this.I;
        }
        if (i2 == 2) {
            j3 = this.H;
        } else {
            if (i2 != 3) {
                return 0L;
            }
            j3 = this.f1074l0;
        }
        return j2 - j3;
    }

    public int d() {
        if (this.E0 == -1) {
            return this.D0;
        }
        if (this.f1066h0 != null) {
            return e() - this.E0;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.BatteryStats
    public void dumpLocked(PrintWriter printWriter, boolean z2, int i2) {
        super.dumpLocked(printWriter, z2, i2);
    }

    public final int e() {
        BluetoothHeadset bluetoothHeadset = this.f1066h0;
        if (bluetoothHeadset == null) {
            return -1;
        }
        List<BluetoothDevice> connectedDevices = bluetoothHeadset.getConnectedDevices();
        if (connectedDevices.size() > 0) {
            return this.f1066h0.getBatteryUsageHint(connectedDevices.get(0));
        }
        return -1;
    }

    public final long f() {
        try {
            File file = new File("/sys/devices/virtual/net/rmnet0/awake_time_ms");
            if (!file.exists()) {
                return 0L;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            return Long.parseLong(line) * 1000;
        } catch (IOException | NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // android.os.BatteryStats
    public void finishIteratingHistoryLocked() {
        this.A = false;
        Parcel parcel = this.f1081p;
        parcel.setDataPosition(parcel.dataSize());
    }

    @Override // android.os.BatteryStats
    public void finishIteratingOldHistoryLocked() {
        this.A = false;
        Parcel parcel = this.f1081p;
        parcel.setDataPosition(parcel.dataSize());
    }

    public int g() {
        return this.f1086r0;
    }

    @Override // android.os.BatteryStats
    public long getBatteryRealtime(long j2) {
        return b(j2);
    }

    @Override // android.os.BatteryStats
    public long getBatteryUptime(long j2) {
        return c(j2);
    }

    @Override // android.os.BatteryStats
    public long getBluetoothOnTime(long j2, int i2) {
        return this.f1064g0.getTotalTimeLocked(j2, i2);
    }

    @Override // android.os.BatteryStats
    public int getCpuSpeedSteps() {
        return Y0;
    }

    @Override // android.os.BatteryStats
    public int getDischargeAmountScreenOff() {
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            i2 = this.f1100y0;
            if (this.f1068i0 && !this.M && (i3 = this.f1086r0) < (i4 = this.f1094v0)) {
                i2 += i4 - i3;
            }
        }
        return i2;
    }

    @Override // android.os.BatteryStats
    public int getDischargeAmountScreenOffSinceCharge() {
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            i2 = this.f1102z0;
            if (this.f1068i0 && !this.M && (i3 = this.f1086r0) < (i4 = this.f1094v0)) {
                i2 += i4 - i3;
            }
        }
        return i2;
    }

    @Override // android.os.BatteryStats
    public int getDischargeAmountScreenOn() {
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            i2 = this.f1096w0;
            if (this.f1068i0 && this.M && (i3 = this.f1086r0) < (i4 = this.f1092u0)) {
                i2 += i4 - i3;
            }
        }
        return i2;
    }

    @Override // android.os.BatteryStats
    public int getDischargeAmountScreenOnSinceCharge() {
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            i2 = this.f1098x0;
            if (this.f1068i0 && this.M && (i3 = this.f1086r0) < (i4 = this.f1092u0)) {
                i2 += i4 - i3;
            }
        }
        return i2;
    }

    @Override // android.os.BatteryStats
    public int getDischargeCurrentLevel() {
        int iG;
        synchronized (this) {
            iG = g();
        }
        return iG;
    }

    @Override // android.os.BatteryStats
    public int getDischargeStartLevel() {
        int iH;
        synchronized (this) {
            iH = h();
        }
        return iH;
    }

    @Override // android.os.BatteryStats
    public long getGlobalWifiRunningTime(long j2, int i2) {
        return this.f1060e0.getTotalTimeLocked(j2, i2);
    }

    @Override // android.os.BatteryStats
    public int getHighDischargeAmountSinceCharge() {
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            i2 = this.f1090t0;
            if (this.f1068i0 && (i3 = this.f1086r0) < (i4 = this.f1084q0)) {
                i2 += i4 - i3;
            }
        }
        return i2;
    }

    @Override // android.os.BatteryStats
    public long getHistoryBaseTime() {
        return this.f1075m;
    }

    @Override // android.os.BatteryStats
    public int getInputEventCount(int i2) {
        return this.Q.getCountLocked(i2);
    }

    @Override // android.os.BatteryStats
    public boolean getIsOnBattery() {
        return this.f1068i0;
    }

    @Override // android.os.BatteryStats
    public Map<String, ? extends g> getKernelWakelockStats() {
        return this.I0;
    }

    @Override // android.os.BatteryStats
    public int getLowDischargeAmountSinceCharge() {
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            i2 = this.f1088s0;
            if (this.f1068i0 && (i3 = this.f1086r0) < (i4 = this.f1084q0)) {
                i2 += (i4 - i3) - 1;
            }
        }
        return i2;
    }

    @Override // android.os.BatteryStats
    public long getNetworkActivityCount(int i2, int i3) {
        if (i2 < 0) {
            return 0L;
        }
        e[] eVarArr = this.Z;
        if (i2 < eVarArr.length) {
            return eVarArr[i2].b(i3);
        }
        return 0L;
    }

    @Override // android.os.BatteryStats
    public boolean getNextHistoryLocked(BatteryStats.HistoryItem historyItem) {
        int iDataPosition = this.f1081p.dataPosition();
        if (iDataPosition == 0) {
            historyItem.clear();
        }
        if (iDataPosition >= this.f1081p.dataSize()) {
            return false;
        }
        historyItem.readDelta(this.f1081p);
        return true;
    }

    @Override // android.os.BatteryStats
    public boolean getNextOldHistoryLocked(BatteryStats.HistoryItem historyItem) {
        boolean z2 = this.f1081p.dataPosition() >= this.f1081p.dataSize();
        if (!z2) {
            this.f1087s.readDelta(this.f1081p);
            this.f1101z |= this.f1087s.cmd == 3;
        }
        BatteryStats.HistoryItem historyItem2 = this.f1099y;
        if (historyItem2 == null) {
            if (!this.f1101z && !z2) {
                Slog.w("BatteryStatsImpl", "Old history ends before new history!");
            }
            return false;
        }
        historyItem.setTo(historyItem2);
        this.f1099y = historyItem2.next;
        if (!this.f1101z) {
            if (z2) {
                Slog.w("BatteryStatsImpl", "New history ends before old history!");
            } else if (!historyItem.same(this.f1087s)) {
                long historyBaseTime = getHistoryBaseTime() + SystemClock.elapsedRealtime();
                u.e eVar = new u.e(new LogWriter(5, "BatteryStatsImpl"));
                eVar.println("Histories differ!");
                eVar.println("Old history:");
                new BatteryStats.HistoryPrinter().printNextItem(eVar, historyItem, historyBaseTime);
                eVar.println("New history:");
                new BatteryStats.HistoryPrinter().printNextItem(eVar, this.f1087s, historyBaseTime);
                eVar.flush();
            }
        }
        return true;
    }

    @Override // android.os.BatteryStats
    public int getPhoneDataConnectionCount(int i2, int i3) {
        return this.Y[i2].getCountLocked(i3);
    }

    @Override // android.os.BatteryStats
    public long getPhoneDataConnectionTime(int i2, long j2, int i3) {
        return this.Y[i2].getTotalTimeLocked(j2, i3);
    }

    @Override // android.os.BatteryStats
    public long getPhoneOnTime(long j2, int i2) {
        return this.S.getTotalTimeLocked(j2, i2);
    }

    @Override // android.os.BatteryStats
    public long getPhoneSignalScanningTime(long j2, int i2) {
        return this.W.getTotalTimeLocked(j2, i2);
    }

    @Override // android.os.BatteryStats
    public int getPhoneSignalStrengthCount(int i2, int i3) {
        return this.V[i2].getCountLocked(i3);
    }

    @Override // android.os.BatteryStats
    public long getPhoneSignalStrengthTime(int i2, long j2, int i3) {
        return this.V[i2].getTotalTimeLocked(j2, i3);
    }

    @Override // android.os.BatteryStats
    public long getRadioDataUptime() {
        return this.C0 == -1 ? this.B0 : f() - this.C0;
    }

    @Override // android.os.BatteryStats
    public long getRadioDataUptimeMs() {
        return getRadioDataUptime() / 1000;
    }

    @Override // android.os.BatteryStats
    public long getScreenBrightnessTime(int i2, long j2, int i3) {
        return this.P[i2].getTotalTimeLocked(j2, i3);
    }

    @Override // android.os.BatteryStats
    public long getScreenOnTime(long j2, int i2) {
        return this.N.getTotalTimeLocked(j2, i2);
    }

    @Override // android.os.BatteryStats
    public int getStartCount() {
        return this.B;
    }

    @Override // android.os.BatteryStats
    public SparseArray<? extends BatteryStats.Uid> getUidStats() {
        return this.f1051a;
    }

    @Override // android.os.BatteryStats
    public long getWifiOnTime(long j2, int i2) {
        return this.f1054b0.getTotalTimeLocked(j2, i2);
    }

    public int h() {
        return this.f1084q0;
    }

    public j i(int i2) {
        j jVar = this.f1051a.get(i2);
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(i2);
        this.f1051a.put(i2, jVar2);
        return jVar2;
    }

    public final Map<String, d> j(byte[] bArr, int i2, boolean z2) {
        byte b2;
        int i3;
        Map<String, d> map;
        int i4;
        byte b3;
        char c2 = 0;
        int i5 = 0;
        while (true) {
            b2 = 10;
            if (i5 >= i2 || bArr[i5] == 10 || bArr[i5] == 0) {
                break;
            }
            i5++;
        }
        int i6 = i5 + 1;
        synchronized (this) {
            Map<String, d> map2 = this.L0;
            Z0++;
            int i7 = i6;
            int i8 = 0;
            while (i7 < i2) {
                int i9 = i7;
                while (i9 < i2 && bArr[i9] != b2 && bArr[i9] != 0) {
                    i9++;
                }
                int i10 = i9 + 1;
                if (i10 >= i2 - 1) {
                    return map2;
                }
                String[] strArr = this.J0;
                long[] jArr = this.K0;
                for (int i11 = i7; i11 < i10; i11++) {
                    if ((bArr[i11] & 128) != 0) {
                        bArr[i11] = 63;
                    }
                }
                boolean procLine = Process.parseProcLine(bArr, i7, i10, z2 ? f1050b1 : f1049a1, strArr, jArr, null);
                String str = strArr[c2];
                int i12 = (int) jArr[1];
                long j2 = z2 ? jArr[2] * 1000 : (jArr[2] + 500) / 1000;
                if (!procLine || str.length() <= 0) {
                    i3 = i10;
                    map = map2;
                    i4 = i8;
                    b3 = b2;
                } else {
                    if (map2.containsKey(str)) {
                        i3 = i10;
                        map = map2;
                        i4 = i8;
                        b3 = b2;
                        d dVar = map.get(str);
                        int i13 = dVar.f1115c;
                        int i14 = Z0;
                        if (i13 == i14) {
                            dVar.f1113a += i12;
                            dVar.f1114b += j2;
                        } else {
                            dVar.f1113a = i12;
                            dVar.f1114b = j2;
                            dVar.f1115c = i14;
                            i8 = i4 + 1;
                        }
                    } else {
                        i3 = i10;
                        map = map2;
                        b3 = b2;
                        map.put(str, new d(i12, j2, Z0));
                        i8++;
                    }
                    i7 = i3;
                    map2 = map;
                    b2 = b3;
                    c2 = 0;
                }
                i8 = i4;
                i7 = i3;
                map2 = map;
                b2 = b3;
                c2 = 0;
            }
            Map<String, d> map3 = map2;
            if (map3.size() != i8) {
                Iterator<d> it = map3.values().iterator();
                while (it.hasNext()) {
                    if (it.next().f1115c != Z0) {
                        it.remove();
                    }
                }
            }
            return map3;
        }
    }

    public void k(Parcel parcel) {
        l(parcel);
    }

    public void l(Parcel parcel) {
        if (parcel.readInt() != -1166707595) {
            throw new ParcelFormatException("Bad magic number");
        }
        m(parcel, false);
        this.B = parcel.readInt();
        this.C = parcel.readLong();
        this.D = 0L;
        this.E = parcel.readLong();
        this.F = 0L;
        this.M = false;
        this.N = new h(null, -1, null, this.f1073l, parcel);
        for (int i2 = 0; i2 < 5; i2++) {
            this.P[i2] = new h(null, (-100) - i2, null, this.f1073l, parcel);
        }
        this.Q = new c(this.f1073l, parcel);
        this.R = false;
        this.S = new h(null, -2, null, this.f1073l, parcel);
        for (int i3 = 0; i3 < 5; i3++) {
            this.V[i3] = new h(null, (-200) - i3, null, this.f1073l, parcel);
        }
        this.W = new h(null, -199, null, this.f1073l, parcel);
        for (int i4 = 0; i4 < 17; i4++) {
            this.Y[i4] = new h(null, (-300) - i4, null, this.f1073l, parcel);
        }
        for (int i5 = 0; i5 < 4; i5++) {
            this.Z[i5] = new e(this.f1073l, parcel);
        }
        this.f1052a0 = false;
        this.f1054b0 = new h(null, -2, null, this.f1073l, parcel);
        this.f1058d0 = false;
        this.f1060e0 = new h(null, -2, null, this.f1073l, parcel);
        this.f1062f0 = false;
        this.f1064g0 = new h(null, -2, null, this.f1073l, parcel);
        this.G = parcel.readLong();
        this.H = parcel.readLong();
        this.I = 0L;
        this.J = parcel.readLong();
        this.K = parcel.readLong();
        this.L = 0L;
        this.f1068i0 = parcel.readInt() != 0;
        this.f1070j0 = false;
        this.f1072k0 = parcel.readLong();
        this.f1074l0 = parcel.readLong();
        this.f1076m0 = parcel.readLong();
        this.f1078n0 = parcel.readLong();
        this.f1080o0 = parcel.readLong();
        this.f1082p0 = parcel.readLong();
        this.f1084q0 = parcel.readInt();
        this.f1086r0 = parcel.readInt();
        this.f1088s0 = parcel.readInt();
        this.f1090t0 = parcel.readInt();
        this.f1096w0 = parcel.readInt();
        this.f1098x0 = parcel.readInt();
        this.f1100y0 = parcel.readInt();
        this.f1102z0 = parcel.readInt();
        this.A0 = parcel.readLong();
        this.B0 = parcel.readLong();
        this.C0 = -1L;
        this.D0 = parcel.readInt();
        this.E0 = -1;
        this.I0.clear();
        int i6 = parcel.readInt();
        for (int i7 = 0; i7 < i6; i7++) {
            if (parcel.readInt() != 0) {
                String string = parcel.readString();
                parcel.readInt();
                this.I0.put(string, new g(this.f1073l, this.f1068i0, parcel));
            }
        }
        this.f1053b.clear();
        this.f1055c.clear();
        this.f1057d.clear();
        this.f1061f.clear();
        this.f1063g.clear();
        this.f1067i.clear();
        this.f1069j.clear();
        this.f1065h.clear();
        Y0 = parcel.readInt();
        int i8 = parcel.readInt();
        this.f1051a.clear();
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = parcel.readInt();
            j jVar = new j(i10);
            jVar.j(this.f1073l, parcel);
            this.f1051a.append(i10, jVar);
        }
    }

    public void m(Parcel parcel, boolean z2) {
        long j2 = parcel.readLong();
        this.f1081p.setDataSize(0);
        this.f1081p.setDataPosition(0);
        int i2 = parcel.readInt();
        int iDataPosition = parcel.dataPosition();
        if (i2 >= 442368) {
            Slog.w("BatteryStatsImpl", "File corrupt: history data buffer too large " + i2);
        } else if ((i2 & (-4)) != i2) {
            Slog.w("BatteryStatsImpl", "File corrupt: history data buffer not aligned " + i2);
        } else {
            this.f1081p.appendFrom(parcel, iDataPosition, i2);
            parcel.setDataPosition(iDataPosition + i2);
        }
        if (z2) {
            o(parcel);
        }
        this.f1075m = j2;
        if (j2 > 0) {
            this.f1075m = (this.f1075m - SystemClock.elapsedRealtime()) + DateUtils.MINUTE_IN_MILLIS;
        }
    }

    public final Map<String, d> n() {
        FileInputStream fileInputStream;
        boolean z2;
        byte[] bArr = new byte[8192];
        try {
            try {
                fileInputStream = new FileInputStream("/proc/wakelocks");
                z2 = false;
            } catch (FileNotFoundException unused) {
                fileInputStream = new FileInputStream("/d/wakeup_sources");
                z2 = true;
            }
            int i2 = fileInputStream.read(bArr);
            fileInputStream.close();
            if (i2 > 0) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (bArr[i3] == 0) {
                        i2 = i3;
                        break;
                    }
                }
            }
            return j(bArr, i2, z2);
        } catch (FileNotFoundException | IOException unused2) {
            return null;
        }
    }

    public void o(Parcel parcel) {
    }

    public void p() {
        Map<String, d> mapN = n();
        if (mapN == null) {
            Slog.w("BatteryStatsImpl", "Couldn't get kernel wake lock stats");
            return;
        }
        for (Map.Entry<String, d> entry : mapN.entrySet()) {
            String key = entry.getKey();
            d value = entry.getValue();
            g gVar = this.I0.get(key);
            if (gVar == null) {
                gVar = new g(this.f1073l, this.f1070j0, true);
                this.I0.put(key, gVar);
            }
            gVar.h(value.f1113a);
            gVar.i(value.f1114b);
            gVar.g(Z0);
        }
        if (mapN.size() != this.I0.size()) {
            Iterator<Map.Entry<String, g>> it = this.I0.entrySet().iterator();
            while (it.hasNext()) {
                g value2 = it.next().getValue();
                if (value2.e() != Z0) {
                    value2.f();
                }
            }
        }
    }

    @Override // android.os.BatteryStats
    public void prepareForDumpLocked() {
        p();
        q();
    }

    public final void q() {
        if (SystemProperties.getBoolean("net.qtaguid_enabled", false)) {
            try {
                NetworkStats networkStatsA = this.N0.a();
                NetworkStats networkStats = this.O0;
                if (networkStats == null) {
                    this.O0 = networkStatsA;
                    return;
                }
                NetworkStats networkStatsSubtract = networkStatsA.subtract(networkStats);
                this.O0 = networkStatsA;
                NetworkStats.Entry values = null;
                int size = networkStatsSubtract.size();
                for (int i2 = 0; i2 < size; i2++) {
                    values = networkStatsSubtract.getValues(i2, values);
                    if (values.rxBytes != 0 && values.txBytes != 0 && values.tag == 0) {
                        j jVarI = i(values.uid);
                        if (this.P0.contains(values.iface)) {
                            jVarI.i(0, values.rxBytes);
                            jVarI.i(1, values.txBytes);
                            this.Z[0].a(values.rxBytes);
                            this.Z[1].a(values.txBytes);
                        } else if (this.Q0.contains(values.iface)) {
                            jVarI.i(2, values.rxBytes);
                            jVarI.i(3, values.txBytes);
                            this.Z[2].a(values.rxBytes);
                            this.Z[3].a(values.txBytes);
                        }
                    }
                }
            } catch (IOException e2) {
                Log.wtf("BatteryStatsImpl", "Failed to read network stats", e2);
            }
        }
    }

    public void r(Parcel parcel, boolean z2) {
        parcel.writeLong(this.f1075m + this.f1093v);
        parcel.writeInt(this.f1081p.dataSize());
        Parcel parcel2 = this.f1081p;
        parcel.appendFrom(parcel2, 0, parcel2.dataSize());
        if (z2) {
            s(parcel);
        }
    }

    public void s(Parcel parcel) {
    }

    @Override // android.os.BatteryStats
    public boolean startIteratingHistoryLocked() {
        this.f1081p.setDataPosition(0);
        this.f1101z = false;
        this.A = true;
        return this.f1081p.dataSize() > 0;
    }

    @Override // android.os.BatteryStats
    public boolean startIteratingOldHistoryLocked() {
        this.f1081p.setDataPosition(0);
        this.f1087s.clear();
        this.f1101z = false;
        this.A = true;
        BatteryStats.HistoryItem historyItem = this.f1097x;
        this.f1099y = historyItem;
        return historyItem != null;
    }

    public void t(Parcel parcel, boolean z2, int i2) {
        p();
        q();
        long jUptimeMillis = SystemClock.uptimeMillis() * 1000;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long jC = c(jUptimeMillis);
        long jB = b(jElapsedRealtime);
        parcel.writeInt(-1166707595);
        r(parcel, false);
        parcel.writeInt(this.B);
        parcel.writeLong(this.C);
        parcel.writeLong(this.E);
        this.N.d(parcel, jB);
        for (int i3 = 0; i3 < 5; i3++) {
            this.P[i3].d(parcel, jB);
        }
        this.Q.b(parcel);
        this.S.d(parcel, jB);
        for (int i4 = 0; i4 < 5; i4++) {
            this.V[i4].d(parcel, jB);
        }
        this.W.d(parcel, jB);
        for (int i5 = 0; i5 < 17; i5++) {
            this.Y[i5].d(parcel, jB);
        }
        for (int i6 = 0; i6 < 4; i6++) {
            this.Z[i6].c(parcel);
        }
        this.f1054b0.d(parcel, jB);
        this.f1060e0.d(parcel, jB);
        this.f1064g0.d(parcel, jB);
        parcel.writeLong(this.G);
        parcel.writeLong(this.H);
        parcel.writeLong(this.J);
        parcel.writeLong(this.K);
        parcel.writeInt(this.f1068i0 ? 1 : 0);
        parcel.writeLong(jC);
        parcel.writeLong(this.f1074l0);
        parcel.writeLong(jB);
        parcel.writeLong(this.f1078n0);
        parcel.writeLong(this.f1080o0);
        parcel.writeLong(this.f1082p0);
        parcel.writeInt(this.f1084q0);
        parcel.writeInt(this.f1086r0);
        parcel.writeInt(this.f1088s0);
        parcel.writeInt(this.f1090t0);
        parcel.writeInt(this.f1096w0);
        parcel.writeInt(this.f1098x0);
        parcel.writeInt(this.f1100y0);
        parcel.writeInt(this.f1102z0);
        parcel.writeLong(this.A0);
        parcel.writeLong(getRadioDataUptime());
        parcel.writeInt(d());
        if (z2) {
            parcel.writeInt(this.I0.size());
            for (Map.Entry<String, g> entry : this.I0.entrySet()) {
                g value = entry.getValue();
                if (value != null) {
                    parcel.writeInt(1);
                    parcel.writeString(entry.getKey());
                    i.c(parcel, value, jB);
                } else {
                    parcel.writeInt(0);
                }
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(Y0);
        if (!z2) {
            parcel.writeInt(0);
            return;
        }
        int size = this.f1051a.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            parcel.writeInt(this.f1051a.keyAt(i7));
            this.f1051a.valueAt(i7).k(parcel, jB);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        t(parcel, true, i2);
    }

    public static final class h extends i {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final j f1130k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final ArrayList<h> f1131l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1132m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f1133n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f1134o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f1135p;

        public h(j jVar, int i2, ArrayList<h> arrayList, ArrayList<Object> arrayList2, Parcel parcel) {
            super(i2, arrayList2, parcel);
            this.f1130k = jVar;
            this.f1131l = arrayList;
            this.f1133n = parcel.readLong();
        }

        public static void e(BatteryStatsImpl batteryStatsImpl, ArrayList<h> arrayList) {
            long jB = batteryStatsImpl.b(SystemClock.elapsedRealtime() * 1000);
            int size = arrayList.size();
            for (int i2 = size - 1; i2 >= 0; i2--) {
                h hVar = arrayList.get(i2);
                long j2 = jB - hVar.f1133n;
                if (j2 > 0) {
                    hVar.f1142g += j2 / ((long) size);
                }
                hVar.f1133n = jB;
            }
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public int a() {
            return this.f1138c;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public long b(long j2) {
            long j3 = this.f1135p;
            long size = 0;
            if (j3 > 0) {
                long j4 = this.f1133n;
                if (j2 > j4 + j3) {
                    j2 = j4 + j3;
                }
            }
            long j5 = this.f1142g;
            if (this.f1132m > 0) {
                long j6 = j2 - this.f1133n;
                ArrayList<h> arrayList = this.f1131l;
                size = j6 / ((long) (arrayList != null ? arrayList.size() : 1));
            }
            return j5 + size;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public void d(Parcel parcel, long j2) {
            super.d(parcel, j2);
            parcel.writeLong(this.f1133n);
        }

        public void f(BatteryStatsImpl batteryStatsImpl) {
            int i2 = this.f1132m;
            this.f1132m = i2 + 1;
            if (i2 == 0) {
                this.f1133n = batteryStatsImpl.b(SystemClock.elapsedRealtime() * 1000);
                ArrayList<h> arrayList = this.f1131l;
                if (arrayList != null) {
                    e(batteryStatsImpl, arrayList);
                    this.f1131l.add(this);
                }
                this.f1138c++;
                this.f1134o = this.f1142g;
            }
        }

        public void g(BatteryStatsImpl batteryStatsImpl) {
            int i2 = this.f1132m;
            if (i2 == 0) {
                return;
            }
            int i3 = i2 - 1;
            this.f1132m = i3;
            if (i3 == 0) {
                ArrayList<h> arrayList = this.f1131l;
                if (arrayList != null) {
                    e(batteryStatsImpl, arrayList);
                    this.f1131l.remove(this);
                } else {
                    long jB = batteryStatsImpl.b(SystemClock.elapsedRealtime() * 1000);
                    this.f1132m = 1;
                    this.f1142g = b(jB);
                    this.f1132m = 0;
                }
                if (this.f1142g == this.f1134o) {
                    this.f1138c--;
                }
            }
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i, android.os.BatteryStats.Timer
        public void logState(Printer printer, String str) {
            super.logState(printer, str);
            printer.println(str + "mNesting=" + this.f1132m + " mUpdateTime=" + this.f1133n + " mAcquireTime=" + this.f1134o);
        }

        public h(j jVar, int i2, ArrayList<h> arrayList, ArrayList<Object> arrayList2) {
            super(i2, arrayList2);
            this.f1130k = jVar;
            this.f1131l = arrayList;
        }
    }

    public static final class g extends i {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1123k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1124l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f1125m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f1126n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f1127o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f1128p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1129q;

        public g(ArrayList<Object> arrayList, boolean z2, Parcel parcel) {
            super(0, arrayList, parcel);
            this.f1123k = parcel.readInt();
            this.f1124l = parcel.readInt();
            this.f1125m = parcel.readLong();
            this.f1126n = parcel.readLong();
            this.f1128p = parcel.readInt() == 1;
            this.f1127o = z2;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public int a() {
            return this.f1138c + ((this.f1127o && this.f1128p) ? this.f1123k - this.f1124l : 0);
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public long b(long j2) {
            return this.f1142g + ((this.f1127o && this.f1128p) ? this.f1125m - this.f1126n : 0L);
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i
        public void d(Parcel parcel, long j2) {
            super.d(parcel, j2);
            parcel.writeInt(this.f1123k);
            parcel.writeInt(this.f1124l);
            parcel.writeLong(this.f1125m);
            parcel.writeLong(this.f1126n);
            parcel.writeInt(this.f1128p ? 1 : 0);
        }

        public int e() {
            return this.f1129q;
        }

        public void f() {
            this.f1128p = false;
            this.f1126n = 0L;
            this.f1124l = 0;
        }

        public void g(int i2) {
            this.f1129q = i2;
        }

        public void h(int i2) {
            if (this.f1127o && this.f1124l == 0) {
                this.f1124l = i2;
                this.f1128p = true;
            }
            this.f1123k = i2;
        }

        public void i(long j2) {
            if (this.f1127o && this.f1126n == 0) {
                this.f1126n = j2;
                this.f1128p = true;
            }
            this.f1125m = j2;
        }

        @Override // com.android.internal.os.BatteryStatsImpl.i, android.os.BatteryStats.Timer
        public void logState(Printer printer, String str) {
            super.logState(printer, str);
            printer.println(str + "mCurrentReportedCount=" + this.f1123k + " mUnpluggedReportedCount=" + this.f1124l + " mCurrentReportedTotalTime=" + this.f1125m + " mUnpluggedReportedTotalTime=" + this.f1126n);
        }

        public g(ArrayList<Object> arrayList, boolean z2, boolean z3) {
            super(0, arrayList);
            this.f1128p = z3;
            this.f1127o = z2;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<Object> f1117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f1119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1122f;

        public e(ArrayList<Object> arrayList, Parcel parcel) {
            this.f1117a = arrayList;
            long j2 = parcel.readLong();
            this.f1122f = j2;
            this.f1118b = j2;
            this.f1119c = parcel.readLong();
            this.f1120d = 0L;
            this.f1121e = parcel.readLong();
            arrayList.add(this);
        }

        public void a(long j2) {
            this.f1118b += j2;
        }

        public long b(int i2) {
            long j2;
            if (i2 == 1) {
                return this.f1120d;
            }
            long j3 = this.f1118b;
            if (i2 == 3) {
                j2 = this.f1121e;
            } else {
                if (i2 == 0) {
                    return j3;
                }
                j2 = this.f1119c;
            }
            return j3 - j2;
        }

        public void c(Parcel parcel) {
            parcel.writeLong(this.f1118b);
            parcel.writeLong(this.f1119c);
            parcel.writeLong(this.f1121e);
        }

        public e(ArrayList<Object> arrayList) {
            this.f1117a = arrayList;
            arrayList.add(this);
        }
    }

    public static class c extends BatteryStats.Counter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f1107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<Object> f1108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1111e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1112f;

        public c(ArrayList<Object> arrayList, Parcel parcel) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.f1107a = atomicInteger;
            this.f1108b = arrayList;
            int i2 = parcel.readInt();
            this.f1112f = i2;
            atomicInteger.set(i2);
            this.f1109c = parcel.readInt();
            this.f1110d = 0;
            this.f1111e = parcel.readInt();
            arrayList.add(this);
        }

        public void a() {
            this.f1107a.incrementAndGet();
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.f1107a.get());
            parcel.writeInt(this.f1109c);
            parcel.writeInt(this.f1111e);
        }

        @Override // android.os.BatteryStats.Counter
        public int getCountLocked(int i2) {
            int i3;
            if (i2 == 1) {
                return this.f1110d;
            }
            int i4 = this.f1107a.get();
            if (i2 == 3) {
                i3 = this.f1111e;
            } else {
                if (i2 == 0) {
                    return i4;
                }
                i3 = this.f1109c;
            }
            return i4 - i3;
        }

        @Override // android.os.BatteryStats.Counter
        public void logState(Printer printer, String str) {
            printer.println(str + "mCount=" + this.f1107a.get() + " mLoadedCount=" + this.f1109c + " mLastCount=" + this.f1110d + " mUnpluggedCount=" + this.f1111e + " mPluggedCount=" + this.f1112f);
        }

        public c(ArrayList<Object> arrayList) {
            this.f1107a = new AtomicInteger();
            this.f1108b = arrayList;
            arrayList.add(this);
        }
    }

    public static abstract class i extends BatteryStats.Timer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<Object> f1137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1138c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1140e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1141f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f1142g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1143h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f1144i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f1145j;

        public i(int i2, ArrayList<Object> arrayList, Parcel parcel) {
            this.f1136a = i2;
            this.f1137b = arrayList;
            this.f1138c = parcel.readInt();
            this.f1139d = parcel.readInt();
            this.f1140e = 0;
            this.f1141f = parcel.readInt();
            this.f1142g = parcel.readLong();
            this.f1143h = parcel.readLong();
            this.f1144i = 0L;
            this.f1145j = parcel.readLong();
            arrayList.add(this);
        }

        public static void c(Parcel parcel, i iVar, long j2) {
            if (iVar == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                iVar.d(parcel, j2);
            }
        }

        public abstract int a();

        public abstract long b(long j2);

        public void d(Parcel parcel, long j2) {
            parcel.writeInt(this.f1138c);
            parcel.writeInt(this.f1139d);
            parcel.writeInt(this.f1141f);
            parcel.writeLong(b(j2));
            parcel.writeLong(this.f1143h);
            parcel.writeLong(this.f1145j);
        }

        @Override // android.os.BatteryStats.Timer
        public int getCountLocked(int i2) {
            int i3;
            if (i2 == 1) {
                return this.f1140e;
            }
            int iA = a();
            if (i2 == 3) {
                i3 = this.f1141f;
            } else {
                if (i2 == 0) {
                    return iA;
                }
                i3 = this.f1139d;
            }
            return iA - i3;
        }

        @Override // android.os.BatteryStats.Timer
        public long getTotalTimeLocked(long j2, int i2) {
            long j3;
            if (i2 == 1) {
                return this.f1144i;
            }
            long jB = b(j2);
            if (i2 == 3) {
                j3 = this.f1145j;
            } else {
                if (i2 == 0) {
                    return jB;
                }
                j3 = this.f1143h;
            }
            return jB - j3;
        }

        @Override // android.os.BatteryStats.Timer
        public void logState(Printer printer, String str) {
            printer.println(str + "mCount=" + this.f1138c + " mLoadedCount=" + this.f1139d + " mLastCount=" + this.f1140e + " mUnpluggedCount=" + this.f1141f);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("mTotalTime=");
            sb.append(this.f1142g);
            sb.append(" mLoadedTime=");
            sb.append(this.f1143h);
            printer.println(sb.toString());
            printer.println(str + "mLastTime=" + this.f1144i + " mUnpluggedTime=" + this.f1145j);
        }

        public i(int i2, ArrayList<Object> arrayList) {
            this.f1136a = i2;
            this.f1137b = arrayList;
            arrayList.add(this);
        }
    }

    public BatteryStatsImpl(Parcel parcel) {
        this.f1051a = new SparseArray<>();
        this.f1053b = new ArrayList<>();
        this.f1055c = new ArrayList<>();
        this.f1057d = new ArrayList<>();
        this.f1059e = new SparseArray<>();
        this.f1061f = new ArrayList<>();
        this.f1063g = new ArrayList<>();
        this.f1065h = new ArrayList<>();
        this.f1067i = new ArrayList<>();
        this.f1069j = new SparseArray<>();
        this.f1071k = new ArrayList<>();
        this.f1073l = new ArrayList<>();
        this.f1077n = false;
        this.f1079o = true;
        this.f1081p = Parcel.obtain();
        this.f1083q = new BatteryStats.HistoryItem();
        this.f1085r = new BatteryStats.HistoryItem();
        this.f1087s = new BatteryStats.HistoryItem();
        this.f1089t = -1;
        this.f1091u = false;
        this.f1093v = 0L;
        this.f1095w = new BatteryStats.HistoryItem();
        this.O = -1;
        this.P = new h[5];
        this.T = -1;
        this.U = -1;
        this.V = new h[5];
        this.X = -1;
        this.Y = new h[17];
        this.Z = new e[4];
        this.f1056c0 = -1;
        this.A0 = 0L;
        this.E0 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.I0 = new HashMap<>();
        this.J0 = new String[3];
        this.K0 = new long[3];
        this.L0 = new HashMap();
        this.M0 = new HashMap<>();
        this.N0 = new NetworkStatsFactory();
        this.P0 = Sets.newHashSet();
        this.Q0 = Sets.newHashSet();
        this.R0 = 0;
        this.S0 = 0;
        this.T0 = 0;
        this.U0 = 0;
        this.V0 = 0;
        this.W0 = null;
        this.X0 = new ReentrantLock();
        a();
        k(parcel);
    }
}
