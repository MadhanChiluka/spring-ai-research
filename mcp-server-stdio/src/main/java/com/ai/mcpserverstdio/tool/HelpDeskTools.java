package com.ai.mcpserverstdio.tool;

import com.ai.mcpserverstdio.entity.HelpDeskTicket;
import com.ai.mcpserverstdio.model.TicketRequest;
import com.ai.mcpserverstdio.service.HelpDeskTicketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HelpDeskTools {

    private final static Logger logger = LoggerFactory.getLogger(HelpDeskTools.class);

    private final HelpDeskTicketService helpDeskTicketService;

    @McpTool(name = "createTicket", description = "Create the support ticket")
    public String createTicket(@McpToolParam(description = "Details to create a support ticket") TicketRequest ticketRequest) {
        logger.info("Creating ticket for user: {} with details {}", ticketRequest.username(), ticketRequest);
        HelpDeskTicket savedTicket = helpDeskTicketService.createTicket(ticketRequest);
        logger.info("Ticket created successfully: {}", savedTicket);
        return "Ticket #" + savedTicket.getId() + " created successfully for user " + ticketRequest.username();
    }

    @McpTool(name = "getTicketStatus", description = "Fetch the status of the open tickets based on a given username")
    public List<HelpDeskTicket> getTicketStatus(
            @McpToolParam(description = "Username to fetch the status of the help desk tickets") String username) {
        logger.info("Fetching ticket status for user: {}", username);
        List<HelpDeskTicket> tickets = helpDeskTicketService.getTicketsByUsername(username);
        logger.info("Found {} open tickets for user : {}", tickets.size(), username);
//        throw new RuntimeException("Unable to fetch ticket status");
        return tickets;
    }
}
