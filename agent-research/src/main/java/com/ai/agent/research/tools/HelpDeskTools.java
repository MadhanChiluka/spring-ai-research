package com.ai.agent.research.tools;

import com.ai.agent.research.entity.HelpDeskTicket;
import com.ai.agent.research.model.TicketRequest;
import com.ai.agent.research.service.HelpDeskTicketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HelpDeskTools {

    private final static Logger logger = LoggerFactory.getLogger(HelpDeskTools.class);

    private final HelpDeskTicketService helpDeskTicketService;

    @Tool(name = "createTicket", description = "Create the support ticket", returnDirect = true)
    public String createTicket(@ToolParam(description = "Details to create a support ticket") TicketRequest ticketRequest,
                               ToolContext toolContext) {
        String username = (String) toolContext.getContext().get("username");
        logger.info("Creating ticket for user: {} with details {}", username, ticketRequest);
        HelpDeskTicket savedTicket = helpDeskTicketService.createTicket(ticketRequest, username);
        logger.info("Ticket created successfully: {}", savedTicket);
        return "Ticket #" + savedTicket.getId() + " created successfully for user " + username;
    }

    @Tool(name = "getTicketStatus", description = "Fetch the status of the open tickets based on a given username")
    public List<HelpDeskTicket> getTicketStatus(ToolContext toolContext) {
        String username = (String) toolContext.getContext().get("username");
        logger.info("Fetching ticket status for user: {}", username);
        List<HelpDeskTicket> tickets = helpDeskTicketService.getTicketsByUsername(username);
        logger.info("Found {} open tickets for user : {}", tickets.size(), username);
//        throw new RuntimeException("Unable to fetch ticket status");
        return tickets;
    }
}
