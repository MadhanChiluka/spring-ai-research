package com.ai.agent.research.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

@Component
public class TimeTools {

    private static final Logger logger = LoggerFactory.getLogger(TimeTools.class);

    @Tool(name = "getCurrentLocalTime", description = "Get the current local time in the user's timezone")
    public String getCurrentLocalTime() {
        logger.info("Fetching current local time");
        return LocalDateTime.now().toString();
    }

    @Tool(name = "getCurrentTime", description = "Get the current time in the specified timezone")
    public String getCurrentTime(@ToolParam(description = "The timezone to use") String timezone) {
        logger.info("Fetching current time for timezone: {}", timezone);
        return LocalTime.now(ZoneId.of(timezone)).toString();
    }
}
