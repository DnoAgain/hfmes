package com.proiot.mes.util;

import java.util.Comparator;

public class WorkActionCompare  implements Comparator {
    public int compare(Object o1, Object o2) {
       WorkAction s1 = (WorkAction) o1;
       WorkAction s2 = (WorkAction) o2;
     return s1.getActionTime().compareTo(s2.getActionTime());
    }
}

