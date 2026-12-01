package com.onboarding.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "workspace_link")
@Data
@NoArgsConstructor
public class WorkspaceLink {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long organizationId;
    private String externalWorkspaceId;
    private String status; // READY, PENDING
}
