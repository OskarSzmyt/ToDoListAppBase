@file:Suppress("FunctionName")
package com.example.todolistapp.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.twotone.Edit
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todolistapp.data.Task
import com.example.todolistapp.ui.theme.ToDoListAppTheme

@Composable
fun ToDoListScreen(modifier: Modifier = Modifier) {
    val sampleTask = Task(
        name = "Przykładowe zadanie",
        description = "To jest przykładowy opis zadania",
        isCompleted = true,
        isImportant = true
    )
    TaskItem(
        task = sampleTask,
        onEditClick = {},
        onDelete = {},
        onCheckedMode = {}
    )
}

@Preview
@Composable
fun ToDoListScreenPreview() {
    ToDoListAppTheme {
        ToDoListScreen()
    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TaskItem(
    task: Task,
    onEditClick: ()-> Unit,
    onDelete: ()-> Unit,
    onCheckedMode: (Boolean)-> Unit,
    modifier: Modifier = Modifier
    ){
    var expanded by remember { mutableStateOf(false) }
    val leftColumnColor = if(task.isImportant) Color.Red else Color.Transparent
    val taskHeight = if(expanded) 200.dp else 50.dp
    val rotationAngle = if(expanded) 180f else 0f
        Surface(
            modifier = modifier.fillMaxWidth().padding(8.dp),
            shape = RoundedCornerShape(12.dp),
            shadowElevation = 4.dp
        )
        {
                Row(
                    modifier=modifier.height(taskHeight).padding(end = 15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,

                ){
                    Box(
                        modifier = Modifier.width(6.dp).height(taskHeight)
                            .background(color = leftColumnColor),
                    ){}
                    Column(
                    ){
                        Row() {
                            Checkbox(
                                checked = task.isCompleted,
                                onCheckedChange = {}

                            )
                        }
                    }
                    Column {
                        Text(
                            text = task.name,
                            modifier = modifier,
                            textDecoration = if(task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                        )
                    }
                    Column {
                        Icon(Icons.TwoTone.Edit, contentDescription = "Edit task")
                    }

                    Column {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Expand",
                            modifier = modifier.size(24.dp).rotate(rotationAngle)
                        )
                    }
                }
//                if(expanded){
//                    Row(
//                        modifier =  modifier.height(150.dp)
//                    ){
//                        Box(
//                            modifier = Modifier.width(6.dp).height(taskHeight)
//                                .background(color = leftColumnColor),
//                        ){}
//                        Text(
//                            text= task.description,
//                            modifier = modifier
//                        )
//                    }
//                }
//            }
        }
}