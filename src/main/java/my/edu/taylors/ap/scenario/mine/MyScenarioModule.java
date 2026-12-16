package my.edu.taylors.ap.scenario.mine;

import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.OutputGuardrail;
import dev.langchain4j.model.chat.ChatModel;
import my.edu.taylors.ap.config.GroupProfile;
import my.edu.taylors.ap.config.Scenario;
import my.edu.taylors.ap.scenario.common.RuleViolationException;
import my.edu.taylors.ap.scenario.common.ScenarioModule;
import my.edu.taylors.ap.scenario.common.StructuredResult;
import my.edu.taylors.ap.guardrail.ScopeInputGuardrail;
import my.edu.taylors.ap.trace.TraceLogger;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.util.List;
import java.util.stream.Stream;

/**
 * Clean Scenario 5 integration point.
 * B1 house-rule services/tools and B4 scenario guardrails are intentionally
 * supplied on separate feature branches.
 */
public class MyScenarioModule implements ScenarioModule {
    private final GroupProfile profile;
    private final Path dataDir;
    private final TraceLogger trace;
    private final ExampleTools tools;

    public MyScenarioModule(GroupProfile profile, Path dataDir, Path runtimeDir,
                            ChatModel model, TraceLogger trace, Clock clock) {
        this.profile = profile;
        this.dataDir = dataDir;
        this.trace = trace;
        this.tools = new ExampleTools(profile, clock, dataDir);
    }

    @Override public Scenario scenario() { return Scenario.TEXTBOOKS; }
    @Override public List<Object> tools() { return List.of(tools); }
    @Override public List<InputGuardrail> inputGuardrails() { return List.of(new ScopeInputGuardrail(trace)); }
    @Override public List<OutputGuardrail> outputGuardrails() { return List.of(new MyOutputGuardrail(trace)); }
    @Override public String structuredActionLabel() { return "Check listing"; }
    @Override public String defaultUserId() { return "STU-201"; }

    @Override public List<Path> dataFiles() {
        if (!Files.isDirectory(dataDir)) return List.of();
        try (Stream<Path> paths = Files.walk(dataDir)) {
            return paths.filter(Files::isRegularFile).sorted().toList();
        } catch (Exception e) {
            throw new IllegalStateException("Unable to list scenario data files", e);
        }
    }

    @Override public StructuredResult runStructured(String userId, String userText)
            throws RuleViolationException {
        throw new RuleViolationException("NOT_IMPLEMENTED",
                "The Scenario 5 structured listing workflow is added with the B1/B3 implementation.");
    }
}
