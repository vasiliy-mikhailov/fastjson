package com.alibaba.json.bvt.serializer.filters;

import junit.framework.TestCase;

import org.junit.Assert;

import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.ArraySerializer;

public class ArraySerializerTest extends TestCase {

    public void test_0() throws Exception {
        SerializeWriter out = new SerializeWriter(1);

        JSONSerializer.write(out, new A[] { new A(), null, null });

        Assert.assertEquals("[{},null,null]", out.toString());
    }

    public void test_1() throws Exception {
        SerializeWriter out = new SerializeWriter(1);

        JSONSerializer.write(out, new A[] {});

        Assert.assertEquals("[]", out.toString());

        new IOUtils();
    }

    public void test_2() throws Exception {
        SerializeWriter out = new SerializeWriter(1);

        JSONSerializer.write(out, new A[] { new A() });

        Assert.assertEquals("[{}]", out.toString());

        new IOUtils();
    }

    public void test_writeNullStringAsEmpty_objectArray_withStringComponentType() throws Exception {
        SerializeWriter out = new SerializeWriter();
        out.config(SerializerFeature.WriteNullStringAsEmpty, true);

        // componentType is String even though the runtime array is Object[]
        ArraySerializer serializer = new ArraySerializer(String.class,
                SerializeConfig.getGlobalInstance().getObjectWriter(String.class));

        JSONSerializer jsonSerializer = new JSONSerializer(out);
        Object[] objectArray = new Object[] { "hello", null, "world" };
        serializer.write(jsonSerializer, objectArray, null, null, 0);

        Assert.assertEquals("[\"hello\",\"\",\"world\"]", out.toString());
    }

    public static class A {

    }
}
