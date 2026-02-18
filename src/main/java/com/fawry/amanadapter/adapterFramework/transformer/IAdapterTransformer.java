package com.fawry.amanadapter.adapterFramework.transformer;

import com.fawry.amanadapter.model.fawryType.FAWRYType;

public interface IAdapterTransformer {
     Object transformRequest(FAWRYType request , FAWRYType response);

     FAWRYType transformResponse(Object response, FAWRYType request);

}
