package com.ai.agent.research.repository;

import com.ai.agent.research.entity.HelpDeskTicket;
import com.google.rpc.Help;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HelpDeskTicketRepository extends JpaRepository<HelpDeskTicket, Long> {

    List<HelpDeskTicket> findByUsername(String username);
}
