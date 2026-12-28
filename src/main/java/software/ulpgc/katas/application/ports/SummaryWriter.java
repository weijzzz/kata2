package software.ulpgc.katas.application.ports;

import software.ulpgc.katas.application.domain.Summary;

import java.io.IOException;
import java.io.OutputStream;

public interface SummaryWriter {
    void write(Summary summary, OutputStream output) throws IOException;
}