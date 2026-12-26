package com.example.taskserver;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class TaskToolsTest {

    @Test
    void createsListsAndCompletesTasks() {
        TaskTools taskTools = new TaskTools();

        TaskItem created = taskTools.createTask("Prepare demo");

        assertThat(created).isEqualTo(new TaskItem("Prepare demo", false));
        assertThat(taskTools.listTasks()).containsExactly(created);
        assertThat(taskTools.completeTask("Prepare demo"))
                .isEqualTo(new TaskItem("Prepare demo", true));
        assertThat(taskTools.listTasks()).containsExactly(new TaskItem("Prepare demo", true));
    }

    @Test
    void rejectsBlankTitlesAndUnknownTasks() {
        TaskTools taskTools = new TaskTools();

        assertThatThrownBy(() -> taskTools.createTask(" "))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> taskTools.completeTask("missing"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
