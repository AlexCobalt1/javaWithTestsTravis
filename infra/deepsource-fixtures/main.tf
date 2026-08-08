# INTENTIONALLY INSECURE TERRAFORM — NEVER RUN `terraform apply`.
# This file is a static-analysis fixture for the DeepSource Terraform analyzer.

terraform {
}

provider "aws" {
  region = "us-east-1"
}

variable "admin_cidr" {
  default = "0.0.0.0/0"
}

resource "aws_s3_bucket" "public_fixture" {
  bucket = "deepsource-insecure-fixture-do-not-create"
  acl    = "public-read"
}

resource "aws_security_group" "open_fixture" {
  name = "deepsource-open-fixture"

  ingress {
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}

resource "aws_db_instance" "public_unencrypted_fixture" {
  allocated_storage   = 20
  engine              = "mysql"
  instance_class      = "db.t3.micro"
  username            = "fixture-user"
  password            = "fake-batch2-database-password"
  publicly_accessible = true
  storage_encrypted   = false
  skip_final_snapshot = true
}

data "aws_iam_policy_document" "wildcard_fixture" {
  statement {
    actions   = ["*"]
    resources = ["*"]
  }
}
