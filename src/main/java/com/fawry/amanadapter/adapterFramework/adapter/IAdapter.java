package com.fawry.amanadapter.adapterFramework.adapter;
import com.fawry.amanadapter.model.fawryType.FAWRYType;

public interface IAdapter {

    FAWRYType execute(FAWRYType request, FAWRYType response);
}
