import csv
import math
from dataclasses import dataclass, field
from enum import Enum
from typing import List


class property(Enum):
    EMPTY = 0
    A_NON_ZERO = 1
    A_ZERO = 2


def format_value(value: float) -> str:
    if isinstance(value, float) and math.isnan(value):
        return "NaN"
    return str(value)


@dataclass
class Block:
    id: str
    value: float = 0
    description: str = ""
    properties: list[property] = field(default_factory=list)
    constrain: list[property] = field(default_factory=list)
    is_error: bool = False
    is_single: bool = False
    is_base_choice: bool = False


@dataclass
class TestFrame:
    id: str = "Frame: "
    type: str = "[STANDARD]"
    frame: list[str] = field(default_factory=list)
    case: list[float] = field(default_factory=list)
    caseId: str = "TC_"


test_frame_filename = "QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_TF_Quadratic.txt"
valid_case_filename = "QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_VALID_TC_Quadratic.csv"
error_case_filename = "QuadraticEquationSolver/lib/src/test/resources/CategoryPartitionTest_ERROR_TC_Quadratic.csv"


@dataclass
class Parameter:
    name: str
    blocks: list[Block]


data = [
    Parameter("a",[
        Block("A1", 2.0, description = "a=positive", properties=property.A_NON_ZERO, is_error=False, is_single=False, is_base_choice=True),
        Block("A2", 0.0, description = "a=zero", properties=property.A_ZERO, is_error=True),
        Block("A3", -2.0, description = "a=negative", properties=property.A_NON_ZERO),
        Block("A4", 1.0e-16,description = "a=near_zero_on_point", properties=property.A_NON_ZERO, is_error=True),
        Block("A5", 1.0e-15, description = "a=near_zero_off_point", properties=property.A_NON_ZERO, is_single=True),
        Block("A6", float('NaN'), description = "a=not_a_number", properties=property.A_NON_ZERO, is_error=True)
    ]),
    Parameter("b",[
        Block("B1", 5.0, description = "b=positive", properties= property.EMPTY, constrain=[property.A_NON_ZERO], is_base_choice=True),
        Block("B2", 0.0, description = "b=zero", properties= property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("B3", -5.0, description = "b=neagtive", properties=property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("B4", 1.0e55, description = "b=extreamly_large", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_error=True),
        Block("B5", float('NaN'), description = "b=not_a_number", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_error=True)
    ]),
    Parameter("c",[
        Block("C1", 3.0, description = "c=positive", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_base_choice=True),
        Block("C2", 0.0, description = "c=zero", properties=property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("C3", -5.0, description = "c=negative", properties=property.EMPTY, constrain=[property.A_NON_ZERO]),
        Block("C4", float('NaN'), description = "c=not_a_number", properties=property.EMPTY, constrain=[property.A_NON_ZERO], is_error=True)
    ]),
]


def find_happy_path(parameters: List[Parameter]):
    base_choices = []
    test_frame_ids = []
    test_case = []
    base_properties = []

    for param in parameters:
        base_choice = next(block for block in param.blocks if block.is_base_choice)
        base_choices.append(base_choice)
        test_frame_ids.append(base_choice.id)
        test_case.append( base_choice.value)
        base_properties.append(base_choice.properties)

    return base_choices, test_frame_ids, test_case, base_properties


def generate_test_frames(parameters: List[Parameter]):
    base_choices, happy_frame_ids, happy_case, base_properties = find_happy_path(parameters)
    valid_case_data =  []
    valid_case_data.append(["TC_ID-0"] + happy_case.copy())
    error_case_data = []
    test_frame_data = [
        TestFrame(
            id="TF_ID-0",
            type="[STANDARD]",
            frame=[choice.description for choice in base_choices],
            case=happy_case.copy(),
            caseId="TC_ID-0",
        )
    ]

    test_id = 1
    for param_index, parameter in enumerate(parameters):
        for block in parameter.blocks:
            if block.id in happy_frame_ids:
                continue

            remaining_properties = base_properties.copy()
            remaining_properties.remove(base_choices[param_index].properties)
            constraints_satisfied = not block.constrain or all(
                constraint in remaining_properties
                for constraint in block.constrain
            )
            if not constraints_satisfied:
                test_id += 1
                continue

            selected_choices = base_choices.copy()
            selected_choices[param_index] = block
            test_case = happy_case.copy()
            test_case[param_index] = block.value

            if block.is_error:
                frame_type = "[ERROR]"
                error_case_data.append(["TC_ID-" + str(test_id)] + test_case)
            elif block.is_single:
                frame_type = "[SINGLE]"
                valid_case_data.append(["TC_ID-" + str(test_id)] + test_case)
            else:
                frame_type = "[STANDARD]"
                valid_case_data.append(["TC_ID-" + str(test_id)] + test_case)

            test_frame_data.append(
                TestFrame(
                    id="TF_ID-" + str(test_id),
                    type=frame_type,
                    frame=[choice.description for choice in selected_choices],
                    case=test_case,
                    caseId="TC_ID-" + str(test_id),
                )
            )
            test_id += 1

    return test_frame_data, valid_case_data, error_case_data


def write_test_frames(test_frame_data: List[TestFrame]) -> None:
    with open(test_frame_filename, mode="w", newline="", encoding="utf-8") as file:
        for test_frame in test_frame_data:
            print(test_frame.id + " " + test_frame.type, file=file)
            print("    Frame: ", end="", file=file)
            print(test_frame.frame, file=file)
            print("    Case: ", end="", file=file)
            print(
                "(a = " + format_value(test_frame.case[0])
                + ", b = " + format_value(test_frame.case[1])
                + ", c = " + format_value(test_frame.case[2]) + ") ",
                file=file,
            )
            print("    Test Case ID: ", test_frame.caseId + "\n", file=file)


def write_case_file(filename: str, case_data: List[list]) -> None:
    with open(filename, mode="w", newline="", encoding="utf-8") as file:
        writer = csv.writer(file)
        writer.writerow(["TC_ID", "a", "b", "c"])
        writer.writerows(
            [
                format_value(value) if isinstance(value, float) else value
                for value in row
            ]
            for row in case_data
        )


def generate_test_frame(parameters: List[Parameter]):
    test_frame_data, valid_case_data, error_case_data = generate_test_frames(parameters)
    write_test_frames(test_frame_data)
    write_case_file(error_case_filename, error_case_data)
    write_case_file(valid_case_filename, valid_case_data)


if __name__ == "__main__":
    generate_test_frame(data)
