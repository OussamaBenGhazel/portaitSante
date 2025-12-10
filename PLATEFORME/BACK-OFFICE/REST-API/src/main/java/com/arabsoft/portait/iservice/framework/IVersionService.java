package com.arabsoft.portait.iservice.framework;

import java.io.IOException;
import java.util.List;

import com.arabsoft.portait.model.framework.Version;

public interface IVersionService {
    List<Version> listVersion() throws IOException;
}
