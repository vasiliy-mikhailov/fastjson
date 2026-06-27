package com.alibaba.json.bvt.parser.deser;

import java.util.Map;

import org.junit.Assert;

import com.alibaba.fastjson.JSON;

import junit.framework.TestCase;

public class MapEntryEmptyTest extends TestCase {

    public void test_empty_object() throws Exception {
        Throwable caught = null;
        try {
            JSON.parseObject("{}", Map.Entry.class);
        } catch (Throwable e) {
            caught = e;
        }
        Assert.assertNull(caught);
    }

    public void test_single_entry() throws Exception {
        Map.Entry entry = JSON.parseObject("{\"key\":\"value\"}", Map.Entry.class);
        Assert.assertNotNull(entry);
        Assert.assertEquals("key", entry.getKey());
        Assert.assertEquals("value", entry.getValue());
    }
}
